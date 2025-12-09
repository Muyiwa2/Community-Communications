package com.community.communication.Index;

import com.community.communication.Approved.ApproverRepository;
import com.community.communication.Approved.Block;
import com.community.communication.Approved.StreetInfo;
import com.community.communication.OrganisationInfo.OrganisationInfoRepository;
import com.community.communication.blockmovenotice.BlockMoveNoticeService;
import com.community.communication.blockmovenotice.BlockMoveNotice;
import com.community.communication.OrganiseBlock.BlockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class IndexController {

    @Autowired
    private ApproverRepository ApproverRepository;
    @GetMapping("/")
    public String redirectToIndex() {
        return "redirect:/Index";
    }
    @Autowired
    private OrganisationInfoRepository OrganisationInfoRepository;
    @Autowired
    private BlockMoveNoticeService blockMoveNoticeService;
    @Autowired
    private BlockRepository blockRepository;


    @GetMapping("/Index")
    public ModelAndView ApprovedList(){
        ModelAndView mav = new ModelAndView("StreetView.html");
        List<Block> Approved = ApproverRepository.getStreetBlocks("");
        List<BlockMoveNotice> notices = blockMoveNoticeService.getActiveNotices();
        mav.addObject("moveNotices", notices);
        mav.addObject("oldBlocks", buildOldLocationBlocks(notices));

        mav.addObject("Approved", Approved);
        return mav;
    }
    
    @GetMapping("/street/{street}")
    public ModelAndView Street(@PathVariable String street){
        ModelAndView mav = new ModelAndView("StreetView.html");
        List<BlockMoveNotice> notices = blockMoveNoticeService.getActiveNotices();
        mav.addObject("moveNotices", notices);
        mav.addObject("oldBlocks", buildOldLocationBlocks(notices));

        if (street.equals("root"))
            street = "";
        
        List<Block> Approved = ApproverRepository.getStreetBlocks(street);
        mav.addObject("Approved", Approved);

        return mav;
    }

    @ResponseBody
    @GetMapping(path="/street-info/{street}", produces=MediaType.APPLICATION_JSON_VALUE)
    public StreetInfo getStreetInfo(@PathVariable String street) {
        StreetInfo info = new StreetInfo(
            street.length() <= 2 ? 
                ApproverRepository.getStreet("root") : 
                ApproverRepository.getStreet(street.substring(0, street.length()-2)), 
            ApproverRepository.getStreet(street),
            ApproverRepository.getSubStreets(street)
        );
        return info;
    }

    @ResponseBody
    @GetMapping("/block-name/{address}")
    public String getBlockName(@PathVariable String address) {
        return OrganisationInfoRepository.getInfo(address).getName();
    }
    

    @GetMapping("/search")
    public ModelAndView submitSearch(@RequestParam("search_value") String search_value) { 
        ModelAndView mav = new ModelAndView("StreetView.html");
        List<Block> Approved = ApproverRepository.getSearch(search_value);
        List<BlockMoveNotice> notices = blockMoveNoticeService.getActiveNotices();
        mav.addObject("moveNotices", notices);
        mav.addObject("oldBlocks", buildOldLocationBlocks(notices));
        mav.addObject("Approved", Approved);
        return mav; 
    }

    @GetMapping("/live-search")
    @ResponseBody
    public List<Block> searchApi(@RequestParam("value") String value) {
        return ApproverRepository.getSearch(value);
    }

private List<Block> buildOldLocationBlocks(List<BlockMoveNotice> notices) {
    List<Block> result = new ArrayList<>();
    for (BlockMoveNotice notice : notices) {
        Block original = blockRepository.ById(notice.getBlockId());
        if (original == null) continue;

        Block ghost = new Block();
        ghost.setId(original.getId());
        ghost.setAddress(notice.getOldAddress());  // старый адрес
        ghost.setName(original.getName());
        ghost.setRoofOption(original.getRoofOption());
        ghost.setRoofColour(original.getRoofColour());
        ghost.setBaseOption(original.getBaseOption());
        ghost.setBaseColour(original.getBaseColour());
        ghost.setForegroundOption(original.getForegroundOption());
        ghost.setForegroundColour(original.getForegroundColour());
        ghost.setFontOptions(original.getFontOptions());
        ghost.setFontColour(original.getFontColour());
        ghost.setMainText(original.getMainText());
        ghost.setLinksText(original.getLinksText());
        ghost.setInfoText(original.getInfoText());
        ghost.setPromoText(original.getPromoText());
        ghost.setApproved(original.isApproved());
        ghost.setSecretHash(original.getSecretHash());

        result.add(ghost);
    }
    return result;
}
}
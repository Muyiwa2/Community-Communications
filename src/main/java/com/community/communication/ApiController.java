package com.community.communication;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ApiController {
  private List<Block> blocks = List.of(
    new Block("01", "main", "link", "info", "promo", true, 0, 0, 0, "#a42445", "#d8c286", "#ff00ff"),
    new Block("02", "main", "link", "info", "promo", true, 1, 0, 0, "#cc7979", "#ccd9dd", "#ff00ff"),
    new Block("03", "main", "link", "info", "promo", true, 0, 1, 0, "#a42445", "#d8c6f0", "#ff00ff"),
    new Block("04", "main", "link", "info", "promo", true, 0, 0, 0, "#a37f69", "#c6f0e2", "#ff00ff"),
    new Block("05", "main", "link", "info", "promo", true, 1, 1, 0, "#8ca396", "#f1edb1", "#ff00ff"),
    new Block("06", "main", "link", "info", "promo", true, 1, 1, 0, "#56586b", "#b3e7f0", "#ff00ff"),
    new Block("07", "main", "link", "info", "promo", true, 1, 0, 0, "#7e909c", "#f0c6cf", "#ff00ff"),
    new Block("08", "main", "link", "info", "promo", true, 0, 1, 0, "#a46824", "#f0dfc6", "#ff00ff")
  );

  @ResponseBody
  @GetMapping(path = "/api/blocks", produces = MediaType.APPLICATION_JSON_VALUE)
  public List<Block> GetBlocks() {
    return blocks;
  }
}
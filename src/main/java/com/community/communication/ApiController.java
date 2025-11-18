package com.community.communication;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class ApiController {
  private List<Block> blocks = List.of(
    new Block("01", "main", "link", "info", "promo", 0, 0, 1),
    new Block("02", "main", "link", "info", "promo", 1, 0, 0),
    new Block("03", "main", "link", "info", "promo", 0, 1, 0)
  );

  @ResponseBody
  @GetMapping(path = "/api/blocks", produces = MediaType.APPLICATION_JSON_VALUE)
  public List<Block> GetBlocks() {
    return blocks;
  }
}
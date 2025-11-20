package com.community.communication;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Block {
  String address, main_text, link_text, info_text, promo_text;
  boolean is_final;
  int roof_option, base_option, foreground_option;
  String roof_colour, base_colour, foreground_colour;
}

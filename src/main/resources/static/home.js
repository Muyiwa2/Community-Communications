$(document).ready(() => {
  // fetch blocks
  $.ajax({
    url: "/api/blocks",
    type: "get",
    success: (blocks, status) => {
      // generate each block image
      for (i = 0; i < blocks.length; i++) {
        let block = blocks[i];

        // create container
        let id = "block-"+i.toString();
        $("main").append($("<div id=\""+id+"\"></div>"));

        // roof
        $.ajax({
          url: "svg-templates/roof/"+block["roof_option"]+".svg",
          success: (svg) => {
            let roof = $(svg.activeElement);
            roof.children("g").attr("fill", block["roof_colour"]);
            roof.attr("class", "roof-svg");
            $("#"+id).append(roof);
          }
        });

        // base
        $.ajax({
          url: "svg-templates/base/"+block["base_option"]+".svg",
          success: (svg) => {
            let base = $(svg.activeElement);
            base.find("text").text(block["address"]);
            base.find("#fill_col").attr("fill", block["base_colour"]);
            base.attr("class", "base-svg");
            $("#"+id).append(base);
          }
        });
      }
    }
  });
});
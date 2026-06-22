package com.shaon.autofire.product;

import com.shaon.autofire.inbox.InboxService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

  Logger logger = LoggerFactory.getLogger(ProductController.class);

  private final InboxService  inboxService;

  public ProductController(InboxService inboxService) {
    this.inboxService = inboxService;
  }


  @PostMapping("/save")
  public ProductDto save(@RequestBody ProductDto dto) {
    logger.info("send to inbox start");
    inboxService.submit(dto);
    logger.info("send to inbox end");
    return dto;

  }

}

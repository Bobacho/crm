package com.example.crm;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.shell.core.command.annotation.EnableCommand;

@SpringBootApplication
@EnableCommand(CrmApplication.class)
public class CrmApplication {

  @Autowired
  private ApplicationContext context;

  public static void main(String[] args) throws Exception {
    SpringApplication.run(CrmApplication.class, args);
  }
}

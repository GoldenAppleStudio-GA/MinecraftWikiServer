package com.goldenapple.minecraftwikiserver;

import org.springframework.stereotype.*;
import org.springframework.web.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.net.http.*;
import java.util.*;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration.class})
public class MinecraftWikiServerApp {

	public static void main(String[] args) {
		SpringApplication.run(MinecraftWikiServerApp.class, args);
	}

}

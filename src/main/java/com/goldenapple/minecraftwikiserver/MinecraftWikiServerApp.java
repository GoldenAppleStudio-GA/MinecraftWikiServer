package com.goldenapple.minecraftwikiserver;

import org.springframework.stereotype.*;
import org.springframework.web.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.sql.*;
import java.io.*;
import java.nio.*;
import java.nio.file.*;
import java.net.*;
import java.net.http.*;
import com.goldenapple.minecraftwikiserver.start.*;
import org.slf4j.*;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration.class})
public class MinecraftWikiServerApp {
	final static Logger logger = LoggerFactory.getLogger(MinecraftWikiServerApp.class);
	public static void main(String[] args) {
		//String[] boot_args = args;
		logger.info("启动参数：{}",args);
		String[] boot_args = {};
		logger.info("服务器文件初始化");
		final ServerFileIniter  file_init = new ServerFileIniter();
		try {
			file_init.init();
        }catch (Exception e){
			logger.error("服务器初始化失败",e);
			logger.error("终止启动流程");
			System.exit(-1);
		};
		logger.info("初始化完成");
		logger.info("启动Spring Boot");
		SpringApplication.run(MinecraftWikiServerApp.class, boot_args);
	};
//	public static HashMap<String,File> get_server_file_list() {
//		HashMap<String,File> server_file_list = new HashMap<String, File>();
//		server_file_list.clear();
//		server_file_list.put("",);
//		return server_file_list;
//	};

}

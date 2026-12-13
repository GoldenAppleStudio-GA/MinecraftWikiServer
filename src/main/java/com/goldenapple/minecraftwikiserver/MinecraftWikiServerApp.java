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
public  class  MinecraftWikiServerApp {
	private static final LinkedHashMap<String,File> server_file_list = new LinkedHashMap<String,File>();
	private static final Logger logger = LoggerFactory.getLogger(MinecraftWikiServerApp.class);
	public static final void main(String[] args) {
		//String[] boot_args = args;
		logger.info("启动参数：{}",args.length == 0 ? args : "[]");
		logger.info("服务器文件初始化");
		set_server_file_list();
		try {
			ServerFileIniter.init(server_file_list);
        }catch (Exception e){
			logger.error("服务器初始化失败",e);
			System.exit(-10);
		};
		logger.info("初始化完成");
		logger.info("启动Spring Boot");
		System.out.print("\n");
		String[] boot_args = {};
		SpringApplication.run(MinecraftWikiServerApp.class, boot_args);
	};
	private static final void set_server_file_list(){
		server_file_list.clear();
		server_file_list.put("config_main",new File("./server-config.json"));
		server_file_list.put("data_directory",new File("./data/"));
		server_file_list.put("resource_directory",new File("./resource/"));
		server_file_list.put("runtime_data_directory",new File("./.goldenapple/"));
		server_file_list.put("config_directory",new File("./config/"));
		server_file_list.put("config_api_settings",new File("./config/api.json"));
		server_file_list.put("config_web_settings",new File("./config/web.json"));
		server_file_list.put("config_data_settings",new File("./config/data.json"));
		server_file_list.put("runtime_data_main",new File("./.goldenapple/runtime.json"));
		server_file_list.put("data_database_user_main",new File("./data/user.db"));
		server_file_list.put("data_database_wiki_main",new File("./data/wiki.db"));
		server_file_list.put("data_database_project_main",new File("./data/project.db"));
		server_file_list.put("data_database_api",new File("./data/api.db"));
		server_file_list.put("data_database_web",new File("./data/web.db"));
		server_file_list.put("data_database_application",new File("./data/application.db"));
		server_file_list.put("resource_web_directory",new File("./resource/web/"));
		server_file_list.put("resource_wiki_directory",new File("./resource/wiki/"));
		server_file_list.put("resource_list",new File("./resource/list-resource.json"));
	};
	public static final LinkedHashMap<String,File> get_server_file_list(){

			return server_file_list;

	};

}

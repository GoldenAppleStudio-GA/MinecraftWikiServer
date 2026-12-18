package com.goldenapple.minecraftwikiserver;

import java.util.*;
import java.io.*;

import com.goldenapple.minecraftwikiserver.start.*;
import org.slf4j.*;
import com.goldenapple.minecraftwikiserver.model.*;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration.class})
public  class  MinecraftWikiServerApp {
	private static final ApplicationConfigStruct server_file_list = new ApplicationConfigStruct();
	private static final Logger logger = LoggerFactory.getLogger(MinecraftWikiServerApp.class);
	public static final void main(String[] args) {
		//String[] boot_args = args;
		logger.info("启动参数：{}",args.length == 0 ? args : "[]");
		try {
			logger.info("服务器文件初始化");
			set_server_file_list();
		}catch (Exception e){
			logger.error("服务器初始化失败：文件管理表设置失败",e);
			System.exit(-10);
		};
		try {
			System.setProperty("java.io.tmpdir",server_file_list.get_file("runtime_temp_directory").getCanonicalPath());
			System.setProperty("org.sqlite.tmpdir", server_file_list.get_file("runtime_temp_directory").getCanonicalPath());
		}catch (Exception e){
			logger.error("服务器初始化失败：SQLite临时目录设置失败",e);
			System.exit(-11);
		};
//		try {
//			ServerFileIniter.init(server_file_list);
//        }catch (Exception e){
//			logger.error("服务器初始化失败",e);
//			System.exit(-10);
//		};
		logger.info("初始化完成");
		logger.info("启动Spring Boot");
		System.out.print("\n");
		String[] boot_args = {};

		SpringApplication.run(MinecraftWikiServerApp.class, boot_args);
	};
	private static final void set_server_file_list() throws Exception{
		server_file_list.remove_all_file();
		try {
			server_file_list.add_file("data_directory", "data", new File("./"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("resource_directory", "resource", new File("./"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("runtime_data_directory", ".goldenapple", new File("./"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("runtime_temp_directory", "temp", new File("./.goldenapple/"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("config_directory", "config", new File("./"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("resource_web_directory", "web", new File("./resource/"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("resource_wiki_directory", "wiki", new File("./resource/"), ApplicationConfigStruct.File_Type.DIRECTORY);
			server_file_list.add_file("config_main", "server-config.json", new File("./"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("config_api_settings", "api.json", new File("./config/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("config_web_settings", "web.json", new File("./config/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("config_data_settings", "data.json", new File("./config/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("runtime_data_main", "runtime.json", new File("./.goldenapple/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_user_main", "user.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_wiki_main", "wiki.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_project_main", "project.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_api", "api.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_web", "web.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("data_database_application", "application.db", new File("./data/"), ApplicationConfigStruct.File_Type.FILE);
			server_file_list.add_file("config_resource_list", "resource.json", new File("./config/"), ApplicationConfigStruct.File_Type.FILE);
		}catch (Exception e){
            throw new Exception();
		};
	};
	public static final ApplicationConfigStruct get_server_file_list(){

			return server_file_list;

	};

}

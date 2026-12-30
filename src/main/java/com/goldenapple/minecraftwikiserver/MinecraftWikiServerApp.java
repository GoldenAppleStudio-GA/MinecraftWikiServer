package com.goldenapple.minecraftwikiserver;

import java.io.*;

import org.slf4j.*;
import com.goldenapple.minecraftwikiserver.model.*;
import com.goldenapple.minecraftwikiserver.start.*;
//import tools.jackson.



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(exclude = { org.springframework.boot.webmvc.autoconfigure.error.ErrorMvcAutoConfiguration.class})
public  class  MinecraftWikiServerApp {
	private static final AppConfigStruct app_file_list = new AppConfigStruct();
	private static final Logger logger = LoggerFactory.getLogger(MinecraftWikiServerApp.class);
	public static final void main(String[] args) {
		//String[] boot_args = args;
		logger.info("启动参数：{}",args.length == 0 ? args : "[]");
		try {
			logger.info("服务器文件初始化");
			set_app_file_list();
			AppFileManager.init_file_list(app_file_list);
		}catch (Exception e){
			logger.error("服务器初始化失败：文件管理表设置失败",e);
			System.exit(-10);
		};
//		try {
//			System.setProperty("java.io.tmpdir",server_file_list.get_file("runtime_temp_directory").getCanonicalPath());
//			System.setProperty("org.sqlite.tmpdir", server_file_list.get_file("runtime_temp_directory").getCanonicalPath());
//		}catch (Exception e){
//			logger.error("服务器初始化失败：SQLite临时目录设置失败",e);
//			System.exit(-11);
//		};
//		try {
//			ServerFileIniter.init(server_file_list);
//        }catch (Exception e){
//			logger.error("服务器初始化失败",e);
//			System.exit(-10);
//		};
		logger.info("初始化完成");
		logger.info("启动Spring Boot");
		System.out.print("\n");
		String[] boot_args = {"--server.port=443"};

		SpringApplication.run(MinecraftWikiServerApp.class, boot_args);
	};
	private static final void set_app_file_list() throws Exception{
		app_file_list.remove_all_file();
		try {
			app_file_list.add_file("data_directory", new AppConfigStruct.File_Entry("data",new File("."), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("resource_directory", new AppConfigStruct.File_Entry("resource", new File("."), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("runtime_data_directory", new AppConfigStruct.File_Entry(".goldenapple", new File("./"), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("runtime_temp_directory", new AppConfigStruct.File_Entry("temp", new File("./.goldenapple/"), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("config_directory", new AppConfigStruct.File_Entry("config", new File("./"), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("resource_web_directory", new AppConfigStruct.File_Entry("web", new File("./resource/"), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("resource_wiki_directory", new AppConfigStruct.File_Entry("wiki", new File("./resource/"), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("certs_directory", new AppConfigStruct.File_Entry("certs",new File("."), AppConfigStruct.File_Type.DIRECTORY));
			app_file_list.add_file("config_main", new AppConfigStruct.File_Entry("server-config.json", new File("./"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("config_api_settings", new AppConfigStruct.File_Entry("api.json", new File("./config/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("config_web_settings", new AppConfigStruct.File_Entry("web.json", new File("./config/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("config_data_settings", new AppConfigStruct.File_Entry("data.json", new File("./config/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("runtime_data_main", new AppConfigStruct.File_Entry("runtime.json", new File("./.goldenapple/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_user_main", new AppConfigStruct.File_Entry("user.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_wiki_main", new AppConfigStruct.File_Entry("wiki.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_project_main", new AppConfigStruct.File_Entry("project.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_api", new AppConfigStruct.File_Entry("api.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_web", new AppConfigStruct.File_Entry("web.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("data_database_application", new AppConfigStruct.File_Entry("application.db", new File("./data/"), AppConfigStruct.File_Type.FILE));
			app_file_list.add_file("config_resource_list", new AppConfigStruct.File_Entry("resource.json", new File("./config/"), AppConfigStruct.File_Type.FILE));
			logger.trace("应用文件表初始化完成");
		}catch (Exception e){
            throw new Exception();
		};
	};
	public static synchronized final AppConfigStruct get_server_file_list(){

			return app_file_list;

	};

}

package com.goldenapple.minecraftwikiserver.start;
import com.goldenapple.minecraftwikiserver.model.*;
import org.springframework.stereotype.*;
import org.springframework.web.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.nio.channels.*;
import java.util.*;
import java.sql.*;
import java.io.*;
import java.nio.*;
import java.nio.file.*;
import java.net.*;
import java.net.http.*;
import com.goldenapple.minecraftwikiserver.start.*;
import tools.jackson.databind.*;
import tools.jackson.databind.json.*;
import org.slf4j.*;

public final class  ServerFileIniter {
    private static final Logger logger = LoggerFactory.getLogger(ServerFileIniter.class);
    public final static void init (ApplicationConfigStruct file_list_obj) throws Exception{


//        File[] file_list_arry = server_file_list.values().toArray(new File[server_file_list.size()]);
//        String[] file_list_keys = server_file_list.keySet().toArray(new String[server_file_list.size()]);
//        for(int i = 0;i < file_list_arry.length;i++){
//            if(file_list_keys[i].endsWith("_directory")){
//                if(!file_list_arry[i].isDirectory()){
//                    logger.warn("服务器必要目录[{}]缺失",file_list_arry[i].getPath());
//                    if(!file_list_arry[i].mkdirs()){
//                        logger.error("服务器必要目录[{}]创建失败",file_list_arry[i].getPath());
//                        throw new IOException();
//                    };
//                };
//            }else {
//                if(!file_list_arry[i].isFile()){
//                    logger.warn("服务器必要文件[{}]缺失",file_list_arry[i].getPath());
//                    if(file_list_arry[i].getParentFile() != null &&  !file_list_arry[i].getParentFile().isDirectory() && !file_list_arry[i].getParentFile().mkdirs() ){
//                        logger.error("服务器必要目录[{}]创建失败",file_list_arry[i].getPath());
//                        throw new IOException();
//                    };
//                    if(!file_list_arry[i].createNewFile() && !file_list_arry[i].exists()){
//                        logger.error("服务器必要文件[{}]创建失败",file_list_arry[i].getPath());
//                        throw new IOException();
//                    };
//                };
//            };
//            };
/*      
        HashMap<String,File> server_file_list = new HashMap<String,File>();
        server_file_list.clear();
        final File config_main = new File("./server-config.json");
        final File data_directory = new File("./data/");
        final File resource_directory = new File("./resource/");
        final File runtime_data_directory = new File("./.goldenapple/");
        final File config_directory = new File("./config/");
        //校验server-config.json
        System.clearProperty("goldenapple.file.config_main");
        if (config_main.isFile()){
            server_file_list.put("config_main",config_main);
            System.setProperty("goldenapple.file.config_main",config_main.getPath());
        }else {
            logger.warn("服务器必要文件缺失：{}",config_main.getPath());
            if (config_main.createNewFile()) {
                logger.info("创建文件{}成功",config_main.getPath());
                server_file_list.put("config_main",config_main);
                System.setProperty("goldenapple.file.config_main",config_main.getPath());
            }else {
                logger.error("服务器必要文件{}创建失败",config_main.getPath());
                throw new IOException();
            };
        };
        //校验data/
        System.clearProperty("goldenapple.file.data_directory");
        if (data_directory.isDirectory()){
            server_file_list.put("data_directory",data_directory);
            System.setProperty("goldenapple.file.data_directory",data_directory.getPath());
        }else {
            logger.warn("服务器必要目录缺失：{}",data_directory.getPath());
            if (data_directory.mkdirs()) {
                logger.info("创建目录{}成功",data_directory.getPath());
                server_file_list.put("data_directory",data_directory);
                System.setProperty("goldenapple.file.data_directory",data_directory.getPath());
            }else {
                logger.error("服务器必要目录{}创建失败",data_directory.getPath());
                throw new IOException();
            };
        };
        //校验resource/
        System.clearProperty("goldenapple.file.resource_directory");
        if (resource_directory.isDirectory()){
            server_file_list.put("resource_directory",resource_directory);
            System.setProperty("goldenapple.file.resource_directory",resource_directory.getPath());
        }else {
            logger.warn("服务器必要目录缺失：{}",resource_directory.getPath());
            if (resource_directory.mkdirs()) {
                logger.info("创建目录{}成功",resource_directory.getPath());
                server_file_list.put("resource_directory",resource_directory);
                System.setProperty("goldenapple.file.resource_directory",resource_directory.getPath());
            }else {
                logger.error("服务器必要目录{}创建失败",resource_directory.getPath());
                throw new IOException();
            };
        };
        //校验.goldenapple/
        System.clearProperty("goldenapple.file.runtime_data_directory");
        if (runtime_data_directory.isDirectory()){
            server_file_list.put("runtime_data_directory",runtime_data_directory);
            System.setProperty("goldenapple.file.runtime_data_directory",runtime_data_directory.getPath());
        }else {
            logger.warn("服务器必要目录缺失：{}",runtime_data_directory.getPath());
            if (runtime_data_directory.mkdirs()) {
                logger.info("创建目录{}成功",runtime_data_directory.getPath());
                server_file_list.put("runtime_data_directory",runtime_data_directory);
                System.setProperty("goldenapple.file.runtime_data_directory",runtime_data_directory.getPath());
            }else {
                logger.error("服务器必要目录{}创建失败",runtime_data_directory.getPath());
                throw new IOException();
            };
        };
        //校验config/
        System.clearProperty("goldenapple.file.config_directory");
        if (config_directory.isDirectory()){
            server_file_list.put("config_directory",config_directory);
            System.setProperty("goldenapple.file.config_directory",config_directory.getPath());
        }else {
            logger.warn("服务器必要目录缺失：{}",config_directory.getPath());
            if (config_directory.mkdirs()) {
                logger.info("创建目录{}成功",config_directory.getPath());
                server_file_list.put("config_directory",config_directory);
                System.setProperty("goldenapple.file.config_directory",config_directory.getPath());
            }else {
                logger.error("服务器必要目录{}创建失败",config_directory.getPath());
                throw new IOException();
            };
        };
        if(!(conifg_main.createNewFile() && data_directory.mkdirs() && resource_directory.mkdirs() && runtime_data_directory.mkdirs() && config_directory.mkdirs())){};
        return server_file_list;
*/
    };
};

package com.goldenapple.minecraftwikiserver.model;

import java.util.*;
import java.io.*;

import org.slf4j.*;

public final class AppConfigStruct {
    public static enum File_Type {
        FILE,
        DIRECTORY;
    }
    public final record File_Entry(String name, File parent, File_Type type) {
        public File get_file()throws Exception{
            return new File(parent, name).getCanonicalFile();
        };
    };
    private final LinkedHashMap<String,File_Entry> app_file_list;
    private final Logger logger;
    public AppConfigStruct(){
        this.app_file_list = new LinkedHashMap<String, File_Entry>();
        this.logger = LoggerFactory.getLogger(AppConfigStruct.class);
        this.app_file_list.put("root",new File_Entry(".",new File("."),File_Type.DIRECTORY));
        this.logger.trace("构造应用配置对象");
    };
    public synchronized void add_file(String file_manage_name,File_Entry file_entry)throws Exception{
        try {
            if ((!file_manage_name.isBlank() && !file_entry.name().isBlank()) && (file_entry.parent() != null && !file_entry.parent().getPath().isBlank()) && file_entry.type() != null && !this.app_file_list.containsKey(file_manage_name)) {
                for (File_Entry file_entry2:app_file_list.values()){
                    if(file_entry.get_file().getCanonicalPath().equals(file_entry2.get_file().getCanonicalPath())){
                        throw new Exception();
                    };
                };
                for (File_Entry file_entry1:app_file_list.values()) {
                    if (file_entry.parent().getCanonicalPath().equals(file_entry1.get_file().getCanonicalPath()) && file_entry1.type() == File_Type.DIRECTORY && file_entry.get_file().getCanonicalFile().toPath().startsWith(file_entry1.get_file().getCanonicalFile().toPath()) && !file_entry.get_file().getCanonicalPath().equals(file_entry1.get_file().getCanonicalPath())) {
                        this.app_file_list.put(file_manage_name,file_entry);
                        this.logger.trace("应用配置对象增加文件：{}",file_manage_name);
                        return;
                    };
                };
            };
            throw new IOException();
        }catch(Exception e){
            this.logger.trace("应用配置对象增加文件失败：{}",file_manage_name,e);
            throw new Exception();
        }
    };
    public synchronized LinkedHashMap<String,File_Entry> get_all_file_entry_list(){
        return new LinkedHashMap<String,File_Entry>(app_file_list);
    };
    public synchronized File_Entry get_file(String file_name){
        return this.app_file_list.get(file_name);
    };
    public synchronized void remove_file(String file_name){
        if(!"root".equals(file_name)) {
            this.app_file_list.remove(file_name);
            this.logger.trace("应用配置对象移除文件：{}",file_name);
        };
    };
    public synchronized void remove_all_file(){
        this.app_file_list.clear();
        this.app_file_list.put("root",new File_Entry(".",new File("."),File_Type.DIRECTORY));
        this.logger.trace("应用配置对象清空文件列表");
    };
}

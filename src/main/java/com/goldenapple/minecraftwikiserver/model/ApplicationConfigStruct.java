package com.goldenapple.minecraftwikiserver.model;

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

public class ApplicationConfigStruct {
    private final LinkedHashMap <String,File> app_file_list;
    private final LinkedHashMap <String,File> app_file_parent_list;
    private final LinkedHashMap <String,File_Type> app_file_type_list;
    public record File_Entry(File file, File parent, File_Type type) {};
    private final Logger logger;
    public enum File_Type {
        FILE,
        DIRECTORY;
    }
    public ApplicationConfigStruct(){
        this.app_file_list = new LinkedHashMap <String,File>();
        this.app_file_type_list = new LinkedHashMap<String, File_Type> ();
        this.app_file_parent_list = new LinkedHashMap<String, File> ();
        this.logger = LoggerFactory.getLogger(ApplicationConfigStruct.class);
        this.app_file_list.put("root",new File("./"));
        this.app_file_parent_list.put("root",null);
        this.app_file_type_list.put("root",File_Type.DIRECTORY);
    };
    public Boolean add_file(String file_manage_name ,String file_name , File parent_file_path ,File_Type type){
        File[] file_list_arry = this.app_file_list.values().toArray(new File[this.app_file_list.size()]);
        File_Type[] file_type_arry = this.app_file_type_list.values().toArray(new File_Type[this.app_file_type_list.size()]);
        //File[] file_parent_arry = this.app_file_parent_list.values().toArray(new File[this.app_file_parent_list.size()]);
        if((file_name == null || file_name.isEmpty())
                || (parent_file_path == null || parent_file_path.getPath().isEmpty())
                || (file_manage_name == null || file_manage_name.isEmpty())
                || type == null
                || this.app_file_list.containsKey(file_manage_name)){
            return false;
        }else {
            for(int i = 0;i<file_list_arry.length;++i){
                try {
                    if (file_list_arry[i].getCanonicalPath().equals(parent_file_path.getCanonicalPath()) && file_type_arry[i] == File_Type.DIRECTORY) {
                        this.app_file_list.put(file_manage_name, new File(parent_file_path.getCanonicalFile(), file_name));
                        this.app_file_type_list.put(file_manage_name, type);
                        this.app_file_parent_list.put(file_manage_name, parent_file_path.getCanonicalFile());
                        return true;
                    };
                }catch (Exception e){
                    return false;
                }
            };
            return false;
        }
    };
    public LinkedHashMap<String,File> get_all_file_list(){
        return new LinkedHashMap<>(this.app_file_list);
    };
    public LinkedHashMap<String,File_Type> get_all_file_type_list(){
        return new LinkedHashMap<>(this.app_file_type_list);
    };
    public LinkedHashMap<String,File> get_all_file_parent_list(){
        return new LinkedHashMap<>(this.app_file_parent_list);
    };
    public File get_file(String file_name){
        return this.app_file_list.get(file_name);
    };
    public void remove_file(String file_name){
        this.app_file_list.remove(file_name);
        this.app_file_type_list.remove(file_name);
        this.app_file_parent_list.remove(file_name);
    };
    public File_Type get_file_type(String file_name){
        return this.app_file_type_list.get(file_name);
    };
    public File get_file_parent(String file_name){
        return this.app_file_parent_list.get(file_name);
    };
    public void remove_all_file(){
        this.app_file_list.clear();
        this.app_file_type_list.clear();
        this.app_file_parent_list.clear();
        this.app_file_list.put("root",new File("./"));
        this.app_file_parent_list.put("root",null);
        this.app_file_type_list.put("root",File_Type.DIRECTORY);
    };
}

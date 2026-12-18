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

public final class ApplicationConfigStruct{
public static enum File_Type {
    FILE,
    DIRECTORY;
}
    public final record File_Entry(String manage_name ,String name, File parent, File_Type type) {};
    private final LinkedHashMap<String,File_Entry> app_file_list;
    private final Logger logger;
    public ApplicationConfigStruct(){
        this.app_file_list = new LinkedHashMap<String, File_Entry>();
        this.logger = LoggerFactory.getLogger(ApplicationConfigStruct.class);
        this.app_file_list.put("root",new File_Entry("root","./",new File("./"),File_Type.DIRECTORY));
    };
    public synchronized void  add_file(File_Entry file_entry)throws Exception{
        if ((!file_entry.manage_name.isEmpty() && !file_entry.name().isEmpty())
                && (file_entry.parent() != null && !file_entry.parent().getPath().isEmpty())
                && file_entry.type() != null
                && !this.app_file_list.containsValue(file_entry)) {
            for (int i = 0; i < app_file_list.size(); ++i) {
                try {
                    if (new File(app_file_list.get(i).parent(),app_file_list.get(i).name).getCanonicalPath().equals(file_entry.parent().getCanonicalPath()) && app_file_list.get(i).type() == File_Type.DIRECTORY) {
                        this.app_file_list.put(file_entry.manage_name(),file_entry);
                    }
                    ;
                } catch (Exception e) {
                    throw new IOException();
                }
            }
        }
        throw new IOException();
    };
    public ArrayList<File_Entry> get_all_file_entry_list(){
        return new ArrayList<File_Entry>(app_file_list);
    };
    public File get_file(String file_name){
        return this.app_file_list.;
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

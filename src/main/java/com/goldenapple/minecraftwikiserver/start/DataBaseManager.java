package com.goldenapple.minecraftwikiserver.start;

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
//import org.sqlite.*;
//import org.sqlite.jdbc4.*;
//import org.sqlite.core.*;
//import org.sqlite.date.*;

import com.goldenapple.minecraftwikiserver.start.*;
import tools.jackson.databind.*;
import tools.jackson.databind.json.*;
import org.slf4j.*;

public final class DataBaseManager{
    private static Boolean jdbc_init = false;
    private static final Logger logger = LoggerFactory.getLogger(DataBaseManager.class);
    private static final HashMap<String, Connection> app_database_list = new HashMap<String, Connection>();
    public static synchronized void init_jdbc() throws Exception{
        if(!jdbc_init) {
            Class.forName("org.sqlite.JDBC");
        }
        jdbc_init = true;
    };
    public static synchronized void init_database(String database_name, File database_file)throws Exception{
        Connection database_connection = DriverManager.getConnection("jdbc:sqlite:"+database_file.getPath());
        app_database_list.put(database_name,database_connection);
    };
    public static void close_database(String database_name)throws Exception{
        app_database_list.get(database_name).close();
    };
}

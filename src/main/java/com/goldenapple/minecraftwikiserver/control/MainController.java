package com.goldenapple.minecraftwikiserver.control;

import com.goldenapple.minecraftwikiserver.model.ApplicationConfigStruct;
import org.springframework.stereotype.*;
import org.springframework.web.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.util.*;
import com.fasterxml.jackson.annotation.*;
//import org.tmatesoft.sqljet.core.*;
//import org.tmatesoft.sqljet.core.table.*;
//import org.tmatesoft.sqljet.core.table.engine.*;
//import org.tmatesoft.sqljet.core.internal.*;
//import org.tmatesoft.sqljet.core.internal.db.*;
//import org.tmatesoft.sqljet.core.internal.memory.*;
//import org.tmatesoft.sqljet.core.internal.table.*;
import tools.jackson.databind.*;
import tools.jackson.databind.json.*;
import java.io.*;
import org.slf4j.*;
import java.nio.*;
import java.nio.file.*;
import java.net.http.*;
import com.goldenapple.minecraftwikiserver.*;

@RestController
public class MainController {
    private final Logger logger = LoggerFactory.getLogger(MainController.class);
    @RequestMapping(value = "/**",produces = "application/json")
    public ApplicationConfigStruct MainGateWay(HttpServletRequest request){
        return MinecraftWikiServerApp.get_server_file_list();
    }
}

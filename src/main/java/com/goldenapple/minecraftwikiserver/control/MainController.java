package com.goldenapple.minecraftwikiserver.control;

import com.goldenapple.minecraftwikiserver.model.AppConfigStruct;
import com.goldenapple.minecraftwikiserver.model.AppConfigStruct.*;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.*;
//import org.tmatesoft.sqljet.core.*;
//import org.tmatesoft.sqljet.core.table.*;
//import org.tmatesoft.sqljet.core.table.engine.*;
//import org.tmatesoft.sqljet.core.internal.*;
//import org.tmatesoft.sqljet.core.internal.db.*;
//import org.tmatesoft.sqljet.core.internal.memory.*;
//import org.tmatesoft.sqljet.core.internal.table.*;
import org.slf4j.*;
import com.goldenapple.minecraftwikiserver.*;

import java.util.LinkedHashMap;

@RestController
public class MainController {
    private final Logger logger = LoggerFactory.getLogger(MainController.class);
    @RequestMapping(value = "/**",produces = "application/json")
    public LinkedHashMap<String, File_Entry> MainGateWay(HttpServletRequest request){
        return MinecraftWikiServerApp.get_server_file_list().get_all_file_entry_list();
    }
}

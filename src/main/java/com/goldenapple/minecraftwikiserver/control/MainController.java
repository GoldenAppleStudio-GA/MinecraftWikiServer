package com.goldenapple.minecraftwikiserver.control;

import org.springframework.stereotype.*;
import org.springframework.web.*;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.net.http.*;
import java.util.*;
import com.fasterxml.jackson.annotation.*;
import org.tmatesoft.sqljet.core.*;
import org.tmatesoft.sqljet.core.table.*;
import org.tmatesoft.sqljet.core.table.engine.*;
import org.tmatesoft.sqljet.core.internal.*;
import org.tmatesoft.sqljet.core.internal.db.*;
import org.tmatesoft.sqljet.core.internal.memory.*;
import org.tmatesoft.sqljet.core.internal.table.*;
import tools.jackson.databind.*;
import tools.jackson.databind.json.*;
import java.io.*;
import java.lang.*;
import java.lang.runtime.*;
import org.slf4j.*;
import java.nio.*;
import java.nio.file.*;

@RestController
public class MainController {
    @RequestMapping(value = "/**",produces = "application/json")
    public String MainGateWay(HttpServletRequest request){
        Logger log = LoggerFactory.getLogger(MainController.class);
       log.debug(String.valueOf(Runtime.getRuntime().totalMemory()));

        return "{\"aaa\":111,\"bbb\":{\"ccc\":333}}";
    }
}

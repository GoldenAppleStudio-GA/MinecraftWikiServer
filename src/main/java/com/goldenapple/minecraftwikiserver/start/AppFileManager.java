package com.goldenapple.minecraftwikiserver.start;
import com.goldenapple.minecraftwikiserver.model.*;
import com.goldenapple.minecraftwikiserver.model.AppConfigStruct.*;
import org.slf4j.*;

public final class AppFileManager {
    private static final Logger logger = LoggerFactory.getLogger(AppFileManager.class);
    public final static synchronized void init_file_list (AppConfigStruct app_file_list) throws Exception{
        try {
            for (AppConfigStruct.File_Entry file_entry:app_file_list.get_all_file_entry_list().values()){
                if(!(file_entry.type() == File_Type.DIRECTORY ? (file_entry.get_file().isDirectory()) : (file_entry.get_file().isFile()))){
                    logger.warn("应用文件(目录)缺失：{}",file_entry.get_file());
                    if(!(file_entry.type() == File_Type.DIRECTORY? (file_entry.get_file().mkdirs()) : (file_entry.get_file().getParentFile().isDirectory()? file_entry.get_file().createNewFile():(file_entry.get_file().getParentFile().mkdirs() & file_entry.get_file().createNewFile())))){
                        if(!(file_entry.type() == File_Type.DIRECTORY?(file_entry.get_file().isDirectory()):(file_entry.get_file().isFile()))) {
                            logger.error("创建文件(目录)失败：{}", file_entry.get_file());
                            throw new Exception();
                        }
                    };
                    logger.info("创建文件(目录)成功：{}",file_entry.get_file());
                };
            };
        }catch (Exception e){
            throw new Exception();
        };
    };
};

package com.hcltech.utils;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class FolderUtils {
	private static final Logger logger = LogManager.getLogger(FolderUtils.class);

	public static void createFolder(String folderName) {
		String path = System.getProperty("user.dir") + File.separator + folderName;
		File folder = new File(path);

		if (!folder.exists()) {
			folder.mkdirs();
			logger.info("Created: " + folderName);
		}
	}
}
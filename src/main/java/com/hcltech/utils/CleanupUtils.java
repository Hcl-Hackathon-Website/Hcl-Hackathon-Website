package com.hcltech.utils;

import java.io.File;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.hcltech.listeners.TestListener;

public class CleanupUtils {
	private static final Logger logger = LogManager.getLogger(CleanupUtils.class);

	public static void deleteFolder(File folder) {
		if (folder.exists()) {
			File[] files = folder.listFiles();
			if (files != null) {
				for (File file : files) {
					if (file.isDirectory()) {
						deleteFolder(file);
					} else {
						file.delete();
					}
				}
			}
			folder.delete();
		}
	}

	public static void cleanProjectFolders() {
		String basePath = System.getProperty("user.dir");
		String[] folders = { "reports", "logs", "screenshots", "test-output" };
		for (String folderName : folders) {
			File folder = new File(basePath + File.separator + folderName);
			if (folder.exists()) {
				deleteFolder(folder);
				logger.info("Deleted: " + folderName);
			} else {
				logger.info("Not Found: " + folderName);
			}
		}
	}
}
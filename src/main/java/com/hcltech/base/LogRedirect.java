package com.hcltech.base;
import java.io.PrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class LogRedirect {
	private static final Logger logger = LogManager.getLogger("ConsoleLogger");
	public static void redirectSystemOut() {
		System.setOut(new PrintStream(System.out) {
			@Override
			public void println(String x) {
				logger.info(x);
			}
		});
	}
}
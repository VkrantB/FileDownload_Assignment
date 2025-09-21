package com.downloadFile;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FileDownloadAssignment {

	public static void main(String[] args) throws InterruptedException {

		String downloadFolderPath = System.getProperty("user.dir")+ File.separator+ "JenkinsDownloads";
		File jenkinsDownloadDir = new File(downloadFolderPath);
		// System.out.println(jenkinsDownloadDir.exists());

		if (!jenkinsDownloadDir.exists()) {
			System.out.println("Jenkins Folder Not present!");
			if (jenkinsDownloadDir.mkdir()) {
				System.out.println("Created Jenkins Download Directory!");
			}
		}
		
		Map<String, Object> prefs=new HashMap();
		prefs.put("download.default_directory", downloadFolderPath);
		prefs.put("download.path_for_dnld", false);
		
		ChromeOptions chromeOptions=new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(chromeOptions);
		driver.get("https://get.jenkins.io/war-stable/2.516.3/jenkins.war");
		
		//Check if the file is downloaded or Not
		
		File jenkinsFile=new File(jenkinsDownloadDir, "jenkins.war");
		
		int timeOutSeconds=30;
		int elapsedTime=0;
		
		while(elapsedTime< timeOutSeconds && !jenkinsFile.exists()) {
			
			Thread.sleep(1000);
			elapsedTime++;
			System.out.println("Waiting for file to Download.......");
		}
		
		if (jenkinsFile.exists()) {
			System.out.println("File Downloaded Successfully...!");
		}
		else {
			System.err.println("File could not be downloaded ! Time Out Errorr");
		}

	}

}

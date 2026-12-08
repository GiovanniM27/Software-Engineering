package threadharness;

import java.io.File;
import NetworkAPIInterface;
import ProcessAPIInterface;
import ProcessAPIImpl;
import ConceptualAPIInterface;
import ConceptualAPIImpl;
import NetworkAPIImpl;
import FileInputSource;
import FileOutputSource;
import Delimiters;


public class TestUser {
	
	// TODO 3: change the type of this variable to the name you're using for your
	// @NetworkAPI interface; also update the parameter passed to the constructor
	private final NetworkAPIInterface coordinator;

	public TestUser(NetworkAPIInterface coordinator) {
		this.coordinator = coordinator;
	}

	public void run(String outputPath) {
		char delimiter = ';';
		String inputPath = "test" + File.separatorChar + "testInputFile.test";
		
		coordinator.configureJob(
		        new FileInputSource(inputPath),
		        new FileOutputSource(outputPath),
		        new Delimiters(
		                Character.toString(delimiter),
		                Character.toString(delimiter)));

	}

}

package threadharness;

import java.io.File;
import apis.NetworkAPIInterface;
import apis.ProcessAPIInterface;
import apis.ProcessAPIImpl;
import apis.ConceptualAPIInterface;
import apis.ConceptualAPIImpl;
import apis.NetworkAPIImpl;
import apis.FileInputSource;
import apis.FileOutputSource;
import apis.Delimiters;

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

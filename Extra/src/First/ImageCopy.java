package First;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

 class ImageCopy {

	public static void main(String[] args) {
		try {
			FileInputStream f1=new FileInputStream("pic2.jpg");
			FileOutputStream f2=new FileOutputStream("copyimg.jpg");
				byte[] b1=f1.readAllBytes();
				f2.write(b1);
				f1.close();
				f2.close();
				//System.out.print(" Image is copy");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

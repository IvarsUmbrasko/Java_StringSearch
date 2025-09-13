import java.util.*;
import java.io.*;

public class LD5_Umbrasko {

	static String readFile(String fileName) {
		try {
			Scanner file = new Scanner(new File(fileName));
			file.close();
			return fileName;
		} catch (FileNotFoundException e) {
			return null;
		}
	}

	static void printLine(int i, String line, int lineCount, String pattern) {
		int pl = pattern.length(), test = 0;
		String underLine = "-", str = "", spaces = "";

		while (test < i) {
			spaces = spaces + " ";
			test++;
		}
		while (pl > 0) {
			str = str + underLine;
			pl--;
		}
		if (i >= 0) {
			System.out.printf("%-5s%-5s%-1s%n", lineCount + 1 + ": ", i, line);
			System.out.printf("%-10s%-1s", "", spaces + str);
			System.out.println();
		}
	}

	static int searchSimple(String s, String p) {
		int pl = p.length();
		int sl = s.length();
		for (int i = 0; i <= sl - pl; i++) {
			int j = 0;
			while (j < pl && s.charAt(i + j) == p.charAt(j)) {
				j++;
			}
			if (j == pl) {
				return i;
			}
		}
		return -1;
	}

	static int searchKMP(String s, String p) {
		int pl = p.length();
		int sl = s.length();
		int[] d = new int[pl];
		d[0] = 0;
		d[1] = 0;

		for (int i = 2; i < pl - 1; i++) {
			for (d[i] = i - 1; d[i] >= 0; d[i]--) {
				if (p.substring(0, d[i] - 1) == p.substring(i - d[i], i - 1)) {
					break;
				}
			}
		}

		int i = 0, j = 0;
		while (i <= sl - pl) {
			while (j < pl && s.charAt(i) == p.charAt(j)) {
				i++;
				j++;
			}
			if (j == pl) {
				return i - pl;
			}
			if (j == 0) {
				i++;
			} else {
				j = d[j];
			}
		}
		return -1;
	}

	static int searchBM(String s, String p) {
		int pl = p.length();
		int sl = s.length();
		int[] d = new int[128];

		for (int i = 0; i < 128; i++) {
			d[i] = -1;
		}

		for (int i = 0; i < pl - 1; i++) {
			d[p.charAt(i)] = i;
		}

		int i = pl - 1;
		int j = pl - 1;
		while (i < sl) {
			while (j >= 0 && s.charAt(i) == p.charAt(j)) {
				i--;
				j--;
			}
			if (j < 0) {
				return i + 1;
			}
			if (d[s.charAt(i)] > j) {
				i = i + pl - j;
				j = pl - 1;
			} else {
				i = i + pl - d[s.charAt(i)] - 1;
				j = pl - 1;
			}
		}
		return -1;
	}

	static void stringSearchInterface(Scanner file) {
		int i = -1;
		int choose, lineCnt = 0, matchCnt = 0;
		try (Scanner sc = new Scanner(System.in)) {
			System.out.print("Write pattern to find : ");
			String pattern = sc.nextLine();
			System.out.println("--------------------------------------------");
			System.out.println("Press 1 to choose Simple search");
			System.out.println("Press 2 to choose KMP search");
			System.out.println("Press 3 to choose BM search");
			System.out.print("Please select search option - ");
			choose = sc.nextInt();
			System.out.println("--------------------------------------------");

			switch (choose) {
			case 1:
				System.out.println("Your choise is Simple search\n");
				while (file.hasNextLine()) {
					String line = file.nextLine();
					i = searchSimple(line, pattern);
					printLine(i, line, lineCnt, pattern);
					lineCnt++;
					if (i >= 0) {
						matchCnt++;
					}
				}
				break;
			case 2:
				System.out.println("Your choise is KMP search\n");
				while (file.hasNextLine()) {
					String line = file.nextLine();
					i = searchKMP(line, pattern);
					printLine(i, line, lineCnt, pattern);
					lineCnt++;
					if (i >= 0) {
						matchCnt++;
					}
				}
				break;
			case 3:
				System.out.println("Your choise is BM search\n");
				while (file.hasNextLine()) {
					String line = file.nextLine();
					i = searchBM(line, pattern);
					printLine(i, line, lineCnt, pattern);
					lineCnt++;
					if (i >= 0) {
						matchCnt++;
					}
				}
				break;
			}
			System.out.println("Pattern found in " + matchCnt + " lines");
		}
	}

	public static void main(String[] args) {
		String stringFile = readFile("../LD5_Umbrasko_Ds/text.txt");
		Scanner sc = new Scanner(System.in);
		if (stringFile == null) {
			System.out.println("Fault to read file text.txt");
			System.out.print("Write another file : ");
			String filename = sc.nextLine();
			try {
				Scanner file = new Scanner(new File("../LD5_Umbrasko_Ds/" + filename + ".txt"));
				stringSearchInterface(file);
				file.close();
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}

		} else {
			try {
				Scanner file = new Scanner(new File("../LD5_Umbrasko_Ds/text.txt"));
				stringSearchInterface(file);
				file.close();
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			}
		}
		sc.close();
	}
}
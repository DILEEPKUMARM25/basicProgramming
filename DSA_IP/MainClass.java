package DSA_IP;


	class Data {
		private String name;
		private int age;
		private double salary;
		private char gender;

		public Data(String name, int age, double salary, char gender) {
			this.name = name;
			this.age = age;
			this.salary = salary;
			this.gender = gender;
		}

		@Override
		public String toString() {
			return "Name: " + name + "\n" + "Age: " + age + "\n" + "Salary: " + salary + "\n" + "Gender: " + gender;
		}
	}

	class DataProcess {
		Data[] d1;

		public DataProcess(int size) {// 4
			d1 = new Data[size];
		}

		public void insertion(int index, Data value) {// new Data("Kanvith", 22, 15000.0, 'M')
			try {
				if (d1[index] == null) {
					d1[index] = value;
					System.out.println("The data is inserted");
				} else {
					System.out.println("The cell is already filled");
				}
			} catch (Exception e) {
				System.out.println("Invalid Data");
			}
		}

		public void print() {
			for (int i = 0; i < d1.length; i++) {
				System.out.println(d1[i].toString());
			}
		}
	}

	class MainClass {
		public static void main(String[] args) {
			DataProcess dp = new DataProcess(4);
			dp.insertion(0, new Data("Manvith", 18, 12000.0, 'M'));
			dp.insertion(1, new Data("Hanvith", 19, 13000.0, 'M'));
			dp.insertion(2, new Data("Janvith", 21, 14000.0, 'M'));
			dp.insertion(3, new Data("Kanvith", 22, 15000.0, 'M'));
			dp.print();
		}
	}



/*
 * 基本数据类型与String的运算
 * 一、
 * 1. String类属于引用数据类型，俗称字符串
 * 2. String类型的变量。使用""的方式进行赋值
 * 3. String中可以包含0，1，多个字符
 * 
 * 二、String与基本数据类型变量间的运算
 * 1. 这里的基本数据类型变量包含boolean在内的8种
 * 2. String与基本数据类型变量只能做连接运算，使用“+”表示。
 * 
 */
public class StringTest {
    public static void main(String[] args) {
        System.out.println("Helloworld");
        
        String str2="";
        String str3="a";//跟char c1='a';完全不一样

        //测试连接运算
        int num1=10;
        boolean b1=true;
        String str1="hello";
        System.out.println(str1+b1+num1);//输出hellotrue10 -直接连接
        
       // String str4=b1+num1+str1; 不可以
        String str4=num1+str1+b1;
        
        System.out.println(str4);

        //如何将Srting类型的变量转换为基本数据类型
        int num2=10;
        String str7=10+"";//“10” //自动类型转换
        String str8="abc";//不能强制转换
        //int num3=(int)str7;  不能强制转换
        System.out.println(Integer.parseInt(str7));//这样强制转换为整数
        //特殊
        System.out.println(3+4+"hello");//输出7hello
        System.out.println('a'+1+"hello");//输出98hello

        System.out.println("*    *");				//输出：*    *
		System.out.println("*\t*");				//输出：*	*//中间是制表符
		System.out.println("*" + "\t" + "*");		//输出：*	*
		System.out.println('*' + "\t" + "*");		//输出：*	*
		System.out.println('*' + '\t' + "*");		//输出：51*//是两个ascii码
		System.out.println('*' + "\t" + '*');		//输出：*	*
		System.out.println("*" + '\t' + '*');		//输出：*	*
		System.out.println('*' + '\t' + '*');		//输出：93

    }
}
/*
 * 要求填写自己的性命、年龄、性别体重、婚姻状况（已婚true，未婚false），联系方式等
 */
class StringExer1{
    public static void main(String[] args) {
        String name ="张三";
        int age = 22;
        char gender = '男';
        double weight = 130.5;
        boolean isMarried=false;
        String phoneNumber = "121232333";

        String info = "name = " + name + ",age = " + age + ",gender = " + gender + ",weight = " + 
			weight + ",isMarried = " + isMarried + ",phoneNumber = " + phoneNumber;

		System.out.println(info);
    }
}

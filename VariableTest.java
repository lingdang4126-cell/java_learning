/*
变量类型：
byte/short/int/long
float/double
char
boolean
引用数据类型：
class 类
array 数组
interface 接口
enum 枚举
annotation 注解
record 记录
*/ 
//不同的类里面变量是不共用的
class VariableTest{
    public static void main(String[] args) {
        int age =10;
        char gender='女';
        System.out.println("age="+age);
        System.out.println("gender="+gender);


}

}
class V2{
    public static void main(String[] args) {
        char gender = '男';
        System.out.println(gender);
    }
}
/*
 * 变量类型
 * 浮点型和整型运用
 * byte字节：1byte=8bits  -128-127
 * short 2字节 -2^15-2^15-1
 * int 4字节 2^31（21亿左右）
 * long 8字节 2^63
 * 浮点类型
 * 单精度 float 4byte -+3.403e38 (比long还大) 但是精度不高
 * 双精度 double 8byte -+1.798e308
 */
class VT1{
    public static void main(String[] args) {
    long xx=12121212L; //long类型后面要加这个

    double d1=12.3;  
    float f1=12.3f; //float类型后面必须加这个

    }
}
/*关于浮点数精度的问题 */
class VT2{
    public static void main(String[] args){
    float f1=12.3f;
    System.out.println(f1);
    System.out.println(0.1+0.2);  //输出 0.30000000000000004 
    float ff1=123123123f;
    float ff2 = ff1+1;
    System.out.println(ff1);
    System.out.println(ff2);
    System.out.println(ff1==ff2);
    }
}
//所以在精度要求很高时，使用BigDecimal类
/*测试字符char类型和布尔类型 
 * char 占用两个字节 java 使用unicode编码，一个字符可以存储一个字母或者一个汉字/一个数字
*/
class VT3{
    public static void main(String[] args) {
        //1.字符类型
        //表示形式1：''，内部只能有且只有一个字符
        //char c1='';char c='as' 不行
        char c1='a';
        char c2='中';
        System.out.println(c2);//可以的，如果不行检查编辑器
        //表示形式2：直接使用unicode值来表示 在这里甚至不能用、u加入注释中
        char c3 = '\u0036';
        System.out.println(c3);
        //表示形式3：转义字符
        char c4 = '\n';//enter
        char c5 ='\t';//tab
        System.out.println("hello"+ c4 +c5 + "world");
        //表示形式4：ASCII  97-a 65-A 48-0
        char c6=97;
        System.out.println(c6);
        System.out.println('1'==1);
    }
}
/* 布尔类型 boolean
 * 只有两个值
 * 跟int是一样的大小，4个字节
 * 运行时看作1/0
 * 但是定义是不可以
*/
class VT4{
    public static void main(String[] args) {
        boolean bo1=true;
        boolean bo2=false;
        //与c不同的是不可以用1/0控制
        //常使用在流程控制语句中
        boolean isMarried = true;
    }
}
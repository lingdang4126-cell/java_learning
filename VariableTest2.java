/*测试基本数据变量间的运算规则
 *  1.自动类型提升
 * byte、short、char-->int-->long(8byte)-->float(4byte)-->double-->string(容量无限大)
 * 特别的：byte、short类型之间做运算结果为int
 *  2. 强制类型转换
 */
//自动类型提升测试  
//容量小的变量与容量大的变量做运算时，结果自动转换为容量大的数据类型
//这里容量大小指表示数据的范围大小
public class VariableTest2 {
   public static void main(String[] args) {
       int i1=10;
       int i2=i1;

       long l1=i1;

       float f1=l1;
       //byte b1=i2;
       //int i3=b1+i1;  这样不行

       //特殊情况：byte与short之间做运算
       byte b2=12;
       short s1=10;
       //short s2=b2+s1;
       
       int i3 = b2+s1;
       //特殊情况char
       char c1='a';
       //c1=b1; 不行
       int i4=c1+b2;//通过

       //练习
       long l2=123L;
       long l3=123;//可以 自动类型提升  int-->double
       //long l4=123123123222;  不行，不加L识别为int，超过限制了

       //float f2=12.3;  不加f不可以  

       byte b5=10;
       //byte b6=b5+1;  不行
       int i5= b5+1;   
      
  } 
}
/*
 * //基本变量类型的强制类型转换
//把本来就容量大的转换为容量小的
关系和上面的是反过来的
 * 强制转换过程中会有精度损失
 */

class VT2_2{
    public static void main(String[] args) {
        double d1=12.9;//自动类型提升
        //int i1=di; 不行
        int i2=(int)d1;
        System.out.println(i2);//输出12，不是四舍五入，是向下取整

        int i3=12;
        float f1=i3;
        System.out.println(f1);//输出12.0；

        int i4=128;
        byte b1=(byte)i4;
        System.out.println(b1);//输出-128 1000 0000 符号位为负

        byte b2=12;
        method(b2);//自动类型提升

        long l2=12L;
        method((int)l2);//这里需要强制类型转换
        
        short s=5;
        s=(short)(s+2);//这里short改成byte也是一样
    }
    //测试2
    public static void method(int num) {
        System.out.println("num="+num);
    }
}


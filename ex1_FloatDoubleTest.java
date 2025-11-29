/*案例1 输出园的面积
 */
class FloatDoubleTest{
    public static void main(String[] args) {
        //定义圆周率变量
        double pi = 3.14;
        
        //定义圆的半径
        double r1=1.2;
        double r2 =2.5;
        int r3=6;

        //计算面积
        double area1 = pi * r1 * r1;
        double area2 = pi * r2 * r2;
        double area3 = pi * r3 * r3;

        //输出
        System.out.println("园1的半径为："+r1+","+"面积为："+area1);
        System.out.println("园1的半径为："+r2+","+"面积为："+area2);
        System.out.println("园1的半径为："+r3+","+"面积为："+area3);
    }
}
/*案例2 华氏度和摄氏度的转换*/
class FloatDoubleTest2{
    public static void main(String[] args) {
        
        double hua = 80;//可以不用加.0

        double she = (hua - 32) / 1.8;

        System.out.println("华氏度"+hua+"对应的摄氏度为："+she+she+"℃");
    }
}
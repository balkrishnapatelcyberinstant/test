package logical;

public class ReverseString {
    static int calcAngle(double h, double m)
    {
        if (h <0 || m < 0 || h >12 || m > 60)
        if (h == 12) h = 0;
             if (m == 60){
            	 m = 0;
            	 h += 1;
            	 if(h>12)
            		 h = h-12;
        } 
        int hour = (int)(0.5 * (h*60 + m));
        int minute = (int)(6*m);
        int angle = Math.abs(hour - minute);
        angle = Math.min(360-angle, angle);
        return angle;
    }
    public static void main (String[] args) 
    {
        System.out.println(calcAngle(9, 60)+" degree");
        System.out.println(calcAngle(3, 30)+" degree");
    }

   
    
}
package Array_01;

public class Exmapl2 {
    public static void main(String[] args) {
        if(args.length<2){
            System.out.println("please enter atlest 2 numbers 😊😊😊");
            System.exit(0);
        }
        /* we can also use below else without else niche bala bhi code run hoga lekin we can also
        terminate the program and run program without else so for temination (kill) we can't use break inside
        the if because break is only use in switch and loops so we use here very important static method
        of System class is exit because it is a static method it is called by class name System.exit()
        and it also take parameter bcz it is a paramertize method without it will throw error
        and parameter will be status code (0, 1) wherer 0 indicate succes and 1 indicate failure
        and java store these code for future as a information
        here we use 0
         */
            int sum =0;
            for(int i=0;i<args.length;i++){
                sum= sum + Integer.parseInt(args[i]);
            }
            System.out.println( "sum is '+' " +sum);
        }
    }


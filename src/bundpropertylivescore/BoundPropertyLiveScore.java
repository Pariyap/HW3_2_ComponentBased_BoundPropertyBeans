/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bundpropertylivescore;

import java.util.Scanner;

/**
 *
 * @author This
 */
public class BoundPropertyLiveScore {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        LiveScoreBean boundsourcebean = new LiveScoreBean();
        Listener1 sub1 = new Listener1();
        Listener1 sub2 = new Listener1();
        Listener2 sub3 = new Listener2();
        boundsourcebean.addPropertyChangeListener(sub1);
        boundsourcebean.addPropertyChangeListener(sub2);
        boundsourcebean.addPropertyChangeListener(sub3);
        String scoreLine;

        while (true) { 
			System.out.print("The new score is: ");
			scoreLine = sc.nextLine();
			
			if (scoreLine.isEmpty()) { 
				System.out.println("End of Live!");
				break;
			}
			else boundsourcebean.setScoreLine(scoreLine); 
		}
	sc.close();
        
        
    }
    
}

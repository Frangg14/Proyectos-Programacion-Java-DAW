/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comparables;

/**
 *
 * @author jmas
 */
public class RectangleComparable extends Rectangle implements Comparable<RectangleComparable>{

    public RectangleComparable(int ample, int alt, String color, boolean farciment) {
        super(ample, alt, color, farciment);
    }
    
    
    @Override
    public int compareTo(RectangleComparable altre) {
        if (this.getArea() > altre.getArea())
            return 1;
        else if (this.getArea() < altre.getArea()) {
            return -1;
        }
        
        return 0;
    }

    @Override
    public String toString() {
        return super.toString() + " Àrea:" + getArea();
    }
    
    
    
}

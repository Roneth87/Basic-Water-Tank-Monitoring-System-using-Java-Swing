import javax.swing.*;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;


class Alarm extends JFrame{
	private JLabel alarmLabel;
	Alarm(){
		setSize(300, 300);
		setLocation(900,200);
		setTitle("Alarm");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		
		this.alarmLabel = new JLabel("Alarm Off");
        this.alarmLabel.setFont(new Font("", 1, 30));
        add(alarmLabel);
      
		setVisible(true);
		
		}
		public void setAlarm(int waterLevel){
			  this.alarmLabel.setText(waterLevel >=50? "Alarm On" : "Alarm Off");
		}
	
}		
		
class Display extends JFrame{
	private JLabel displayLable;
	
	Display(){
		setSize(300,300);
		setLocation(600,200);
		setTitle("Water Level Display");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		this.displayLable = new JLabel("Water level is - 0");
		this.displayLable.setFont(new Font("" , 1,30));
		add(displayLable);
		
		
		setVisible(true);
		}
	
	public void setDisplay(int waterLevel){
			this.displayLable.setText("Water level is - " + waterLevel);
		}
	}

class Spliter extends JFrame{
	private JLabel spliterLable;
	
	Spliter(){
		setSize(300,300);
		setLocation(300,200);
		setTitle("Spliter");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		this.spliterLable = new JLabel("Spliter off");
		this.spliterLable.setFont(new Font("" , 1,30));
		add(spliterLable);
		
		setVisible(true);
		}
		
		public void setSpliter(int waterLevel){
			this.spliterLable.setText(waterLevel >=75? "Spliter On" : "Spliter Off");
			}
	}
	
class SMS extends JFrame{
	private JLabel smsLabel;
	
	SMS(){
		setSize(500,300);
		setLocation(300,500);
		setTitle("SMS Sender");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLayout(new FlowLayout());
		
		this.smsLabel = new JLabel();
		this.smsLabel.setFont(new Font("" , 1,30));
		add(smsLabel);
		
		setVisible(true);
		}
		
		public void setSMS(int waterLevel){
			if(waterLevel>=50){
				this.smsLabel.setText("Water level is - " +waterLevel+" ,"+"Danger..");
			}else{
				this.smsLabel.setText("");	
				}
		}
	
	
	}	
		
			
		
class ControlRoom{
	private Alarm alarm;
	private Display display;
	private Spliter spliter;
	private SMS sms;
	
	private int waterLevel = 0;
	
	public void setAlarm(Alarm alarm){
		this.alarm = alarm;
		}
		
	public void setDisplay(Display display){
		this.display = display;
		}
	
	public void setSpliter(Spliter spliter){
		this.spliter = spliter;
		}
		
	public void setSMS(SMS sms){
		this.sms = sms;
		}
		
	public void setWaterlevel(int waterLevel){
		if(this.waterLevel != waterLevel){
			this.waterLevel = waterLevel;
			notifyRoom();
			}
		
		}
		
	public void notifyRoom(){
		this.alarm.setAlarm(waterLevel);
		this.display.setDisplay(waterLevel);
		this.spliter.setSpliter(waterLevel);
		this.sms.setSMS(waterLevel);
		}
		
	
	}
	
class WaterTank extends JFrame{

    private JSlider waterLevelSlider;
    private int waterLevel = 0;
    private ControlRoom controlRoom;

    
    WaterTank(ControlRoom controlRoom){
        this.controlRoom = controlRoom;
        setSize(300, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Water Tank");
        setLocation(0,200);

        this.waterLevelSlider = new JSlider(JSlider.VERTICAL,0,100,0);
        this.waterLevelSlider.setMajorTickSpacing(10);
        this.waterLevelSlider.setPaintLabels(true);
        this.waterLevelSlider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                waterLevel = waterLevelSlider.getValue();
                controlRoom.setWaterlevel(waterLevel);
            }
        });

        add(waterLevelSlider);

        setVisible(true);
    }

}
		

class Demo{
	public static void main(String[] args) {
		ControlRoom controlRoom = new ControlRoom();
		  controlRoom.setAlarm(new Alarm());
		  controlRoom.setDisplay(new Display());
		  controlRoom.setSpliter(new Spliter());
		  controlRoom.setSMS(new SMS());
		  
		   new WaterTank(controlRoom);
    }
}

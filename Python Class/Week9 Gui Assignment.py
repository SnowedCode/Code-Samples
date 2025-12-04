import tkinter

class MPGGui:
    def __init__(self):
        self.main_win = tkinter.Tk()

        #Making the frames
        self.Total_gallon_frame = tkinter.Frame()
        self.Full_Mileage_frame = tkinter.Frame()
        self.MPG_Display_frame = tkinter.Frame()
        self.Button_frame = tkinter.Frame()

        #Filling the gallon frame
        self.Gallon_prompt = tkinter.Label(self.Total_gallon_frame, text = "Please enter how many gallons the tank can hold")
        self.Gallon_entry = tkinter.Entry(self.Total_gallon_frame, width = 5)
        self.Gallon_prompt.pack(side = "left")
        self.Gallon_entry.pack(side = "left")

        #Filling the Mileage Frame
        self.Mileage_prompt = tkinter.Label(self.Full_Mileage_frame, text = "Please enter how many miles a full tank gets")
        self.Mileage_entry = tkinter.Entry(self.Full_Mileage_frame, width = 5)
        self.Mileage_prompt.pack(side = "left")
        self.Mileage_entry.pack(side="left")

        #Filling the Display Frame
        self.Display_disc = tkinter.Label(self.MPG_Display_frame, text = "This is the cars MPG")
        self.MPGValue = tkinter.StringVar()
        self.MPG_label = tkinter.Label(self.MPG_Display_frame, textvariable= self.MPGValue)
        self.Display_disc.pack(side = "left")
        self.MPG_label.pack(side = "left")

        #Filling the Button Frame
        self.Calculate_button = tkinter.Button(self.Button_frame, text = "Calculate", command = self.Calculate)
        self.Quit_button = tkinter.Button(self.Button_frame, text = "Quit", command = self.main_win.destroy)
        self.Calculate_button.pack(side = "left")
        self.Quit_button.pack(side = "left")

        #Filling the Window
        self.Total_gallon_frame.pack()
        self.Full_Mileage_frame.pack()
        self.MPG_Display_frame.pack()
        self.Button_frame.pack()

        tkinter.mainloop()


    #Creating the Calculate function
    def Calculate(self):
        gallons = float(self.Gallon_entry.get())
        miles = float(self.Mileage_entry.get())
        MPG = miles / gallons
        self.MPGValue.set(MPG)






my_MPG = MPGGui()

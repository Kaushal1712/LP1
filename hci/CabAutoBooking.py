from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Cab/Auto Booking app")
root.geometry("380x300")

Label(root, text="Pickup Location").pack()
pickup = Entry(root)
pickup.pack()

Label(root, text="Drop Location").pack()
drop = Entry(root)
drop.pack()

Label(root, text="Select Vehicle").pack()
veh = StringVar(value="Auto")
Radiobutton(root,text="Auto", variable=veh, value="Auto").pack()
Radiobutton(root,text="Cab", variable=veh, value="Cab").pack()

def book():
    messagebox.showinfo("Booking",f"{veh.get()} booked!\n From :{pickup.get()}\nTo: {drop.get()}")

Button(root,text="Book ride", command=book).pack(pady=10)

root.mainloop()
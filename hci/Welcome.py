from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Welcome Screen")
root.geometry("380x220")

Label(root, text="Welcome to my App", font=("Arial",16,"bold")).pack(pady=12)
Label(root, text="Simple Tkinter GUI").pack()

def cont():
    messagebox.showinfo("Next", "Welcome! Let's Continue.")
    root.destroy()

Button(root,text="Continue",command=cont).pack(pady=15)

root.mainloop()

from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Sports Registration")
root.geometry("300x280")

Label(root, text="Name").pack()
name = Entry(root); name.pack()

Label(root, text="Age").pack()
age = Entry(root); age.pack()

Label(root, text="Gender").pack()
g = StringVar()
Radiobutton(root, text="Male", variable=g, value="Male").pack(anchor="w")
Radiobutton(root, text="Female", variable=g, value="Female").pack(anchor="w")

Label(root, text="Sport").pack()
sport = Entry(root); sport.pack()

def submit():
    msg = f"Name: {name.get()}\nAge: {age.get()}\nGender: {g.get()}\nSport: {sport.get()}"
    messagebox.showinfo("Registration Details", msg)

Button(root, text="Submit", command=submit).pack(pady=10)
root.mainloop()

from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Student Registration")
root.geometry("300x300")

Label(root,text="Name").pack()
name = Entry(root)
name.pack()

Label(root,text="Age").pack()
age = Entry(root)
age.pack()

Label(root,text="Gender").pack()
gender = StringVar()
Radiobutton(root,text="Male",variable=gender,value="Male").pack()
Radiobutton(root,text="Female",variable=gender,value="Female").pack()

Label(root,text="Course").pack()
course = Entry(root)
course.pack()

def submit():
    info = f"Name: {name.get()}\nAge: {age.get()}\nGender: {gender.get()}\nCourse: {course.get()}"
    messagebox.showinfo("Registration Info", info)

Button(root, text="Submit",command=submit).pack(pady=10)

root.mainloop()
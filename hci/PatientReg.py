from tkinter import *
from tkinter import messagebox

root = Tk()
root.title("Patient Registration")
root.geometry("350x400")

Label(root, text="Name").pack()
name = Entry(root); name.pack()

Label(root, text="Age").pack()
age = Entry(root); age.pack()

Label(root, text="Department").pack()
dept = Listbox(root, height=3)
for d in ["General", "ENT", "Cardiology"]:
    dept.insert(END, d)
dept.pack()

Label(root, text="Symptoms").pack()
f, c = IntVar(), IntVar()
Checkbutton(root, text="Fever", variable=f).pack(anchor="w")
Checkbutton(root, text="Cough", variable=c).pack(anchor="w")

Label(root, text="Address").pack()
addr = Text(root, height=3, width=25); addr.pack()

def submit():
    symptoms = []
    if f.get(): symptoms.append("Fever")
    if c.get(): symptoms.append("Cough")
    info = f"Name: {name.get()}\nAge: {age.get()}\nDept: {dept.get(ACTIVE)}\nSymptoms: {', '.join(symptoms) or 'None'}\nAddress: {addr.get('1.0', END)}"
    messagebox.showinfo("Patient Info", info)

Button(root, text="Submit", command=submit).pack(pady=8)
root.mainloop()

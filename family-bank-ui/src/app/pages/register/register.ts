import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    RouterLink
  ],
  templateUrl: './register.html',
  styleUrl: './register.css'
})
export class RegisterComponent {

  family = {
    familyHeadName: '',
    mobileNumber: '',
    email: '',
    password: '',
    address: ''
  };

  constructor(
    private authService: AuthService,
    private router: Router
  ) {}

  register() {

    if (!this.family.familyHeadName.trim()) {
      alert('Family Head Name is required');
      return;
    }

    if (!this.family.mobileNumber.trim()) {
      alert('Mobile Number is required');
      return;
    }

    if (!/^\d{10}$/.test(this.family.mobileNumber)) {
      alert('Mobile Number must contain exactly 10 digits');
      return;
    }

    if (!this.family.email.trim()) {
      alert('Email is required');
      return;
    }

    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(this.family.email)) {
      alert('Enter a valid Email Address');
      return;
    }

    if (!this.family.password.trim()) {
      alert('Password is required');
      return;
    }

    if (this.family.password.length < 6) {
      alert('Password must contain at least 6 characters');
      return;
    }

    if (!this.family.address.trim()) {
      alert('Address is required');
      return;
    }

    this.authService.register(this.family)
      .subscribe({

        next: (response: any) => {

          alert(
            'Registration Successful\n\nFamily Account Number: ' +
            response.familyAccountNumber
          );

          this.family = {
            familyHeadName: '',
            mobileNumber: '',
            email: '',
            password: '',
            address: ''
          };

          this.router.navigate(['/login']);
        },

        error: (error: any) => {

          console.error(error);

          if (error.error?.message) {
            alert(error.error.message);
          } else {
            alert('Registration Failed');
          }

        }

      });

  }

}
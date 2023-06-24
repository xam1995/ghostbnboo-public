import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import {HttpClientModule} from "@angular/common/http";
import { ListingItemComponent } from './components/listing-item/listing-item.component';
import { NavbarComponent } from './components/navbar/navbar.component';
import { HomeComponent } from './pages/home/home.component';
import { ErrorComponent } from './pages/error/error.component';
import { ErrorMessageComponent } from './components/error-message/error-message.component';
import {NgOptimizedImage} from "@angular/common";
import { CurrentChatComponent } from './components/current-chat/current-chat.component';
import { ListingDescriptionFormComponent } from './components/listing-description-form/listing-description-form.component';
import { ListingHeaderComponent } from './components/listing-header/listing-header.component';
import { ListingInfoComponent } from './components/listing-info/listing-info.component';
import { LogoutMessageComponent } from './components/logout-message/logout-message.component';
import { ProfileFormComponent } from './components/profile-form/profile-form.component';
import { RegistrationFormComponent } from './components/registration-form/registration-form.component';
import { ReviewDisplayComponent } from './components/review-display/review-display.component';
import { ReviewFormComponent } from './components/review-form/review-form.component';
import { SidebarChatsComponent } from './components/sidebar-chats/sidebar-chats.component';
import { UserLoginFormComponent } from './components/user-login-form/user-login-form.component';
import { RegistrationComponent } from './pages/registration/registration.component';
import { ListingComponent } from './pages/listing/listing.component';
import { ProfileComponent } from './pages/profile/profile.component';
import { ChatComponent } from './pages/chat/chat.component';
import { LoginComponent } from './pages/login/login.component';
import { LogoutComponent } from './pages/logout/logout.component';
import { ReviewComponent } from './pages/review/review.component';
import { ListingFormComponent } from './pages/listing-form/listing-form.component';
import { FooterComponent } from './components/footer/footer.component';

@NgModule({
  declarations: [
    AppComponent,
    ListingItemComponent,
    NavbarComponent,
    HomeComponent,
    ErrorComponent,
    ErrorMessageComponent,
    CurrentChatComponent,
    ListingDescriptionFormComponent,
    ListingHeaderComponent,
    ListingInfoComponent,
    LogoutMessageComponent,
    ProfileFormComponent,
    RegistrationFormComponent,
    ReviewDisplayComponent,
    ReviewFormComponent,
    SidebarChatsComponent,
    UserLoginFormComponent,
    RegistrationComponent,
    ListingComponent,
    ProfileComponent,
    ChatComponent,
    LoginComponent,
    LogoutComponent,
    ReviewComponent,
    ListingFormComponent,
    FooterComponent
  ],
    imports: [
        BrowserModule,
        AppRoutingModule,
        HttpClientModule,
        NgOptimizedImage
    ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }

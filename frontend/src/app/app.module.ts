import {NgModule} from '@angular/core';
import {BrowserModule} from '@angular/platform-browser';

import {AppRoutingModule} from './app-routing.module';
import {AppComponent} from './app.component';
import {HttpClientModule} from "@angular/common/http";
import {ListingItemComponent} from './components/listing-item/listing-item.component';
import {NavbarComponent} from './components/navbar/navbar.component';
import {HomeComponent} from './pages/home/home.component';
import {ErrorComponent} from './pages/error/error.component';
import {ErrorMessageComponent} from './components/error-message/error-message.component';
import {NgOptimizedImage} from "@angular/common";
import {CurrentChatComponent} from './components/current-chat/current-chat.component';
import {
  ListingDescriptionFormComponent
} from './components/listing-description-form/listing-description-form.component';
import {ListingHeaderComponent} from './components/listing-header/listing-header.component';
import {ListingInfoComponent} from './components/listing-info/listing-info.component';
import {LogoutMessageComponent} from './components/logout-message/logout-message.component';
import {ProfileFormComponent} from './components/profile-form/profile-form.component';
import {RegistrationFormComponent} from './components/registration-form/registration-form.component';
import {ReviewDisplayComponent} from './components/review-display/review-display.component';
import {ReviewFormComponent} from './components/review-form/review-form.component';
import {SidebarChatsComponent} from './components/sidebar-chats/sidebar-chats.component';
import {UserLoginFormComponent} from './components/user-login-form/user-login-form.component';
import {RegistrationComponent} from './pages/registration/registration.component';
import {ListingComponent} from './pages/listing/listing.component';
import {ProfileComponent} from './pages/profile/profile.component';
import {ChatComponent} from './pages/chat/chat.component';
import {LoginComponent} from './pages/login/login.component';
import {LogoutComponent} from './pages/logout/logout.component';
import {ReviewComponent} from './pages/review/review.component';
import {ListingFormComponent} from './pages/listing-form/listing-form.component';
import {FooterComponent} from './components/footer/footer.component';
import {NgbModule} from '@ng-bootstrap/ng-bootstrap';
import {ReactiveFormsModule, FormsModule} from "@angular/forms";
import {NoopAnimationsModule} from '@angular/platform-browser/animations';
import { ListingsComponent } from './pages/listings/listings.component';
import { SpookyAiComponent } from './components/spooky-ai/spooky-ai.component';
import { SpookyHouseComponent } from './components/spooky-house/spooky-house.component';
import { SignupSuccessComponent } from './pages/signup-success/signup-success.component';
import { SignupSuccessMessageComponent } from './components/signup-success-message/signup-success-message.component';
import { ProfileEditComponent } from './pages/profile-edit/profile-edit.component';
import { ProfileEditingComponent } from './components/profile-editing/profile-editing.component';
import {MatIconModule} from "@angular/material/icon";
import { ReviewEditComponent } from './pages/review-edit/review-edit.component';
import { LoginSuccessMessageComponent } from './components/login-success-message/login-success-message.component';
import { LoginSuccessComponent } from './pages/login-success/login-success.component';
import { TermsComponent } from './pages/terms/terms.component';
import { TermsOfServiceComponent } from './components/terms-of-service/terms-of-service.component';
import { PrivacyComponent } from './pages/privacy/privacy.component';
import { PrivacyStatementComponent } from './components/privacy-statement/privacy-statement.component';

@NgModule({
  declarations: [
    AppComponent,
    ListingItemComponent,
    NavbarComponent,
    ErrorComponent,
    HomeComponent,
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
    FooterComponent,
    ListingsComponent,
    SpookyAiComponent,
    SpookyHouseComponent,
    SignupSuccessComponent,
    SignupSuccessMessageComponent,
    ProfileEditComponent,
    ProfileEditingComponent,
    ReviewEditComponent,
    LoginSuccessMessageComponent,
    LoginSuccessComponent,
    TermsComponent,
    TermsOfServiceComponent,
    PrivacyComponent,
    PrivacyStatementComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    NgOptimizedImage,
    NgbModule,
    ReactiveFormsModule,
    NoopAnimationsModule,
    MatIconModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule {
}

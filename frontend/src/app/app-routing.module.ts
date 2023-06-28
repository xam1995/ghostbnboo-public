import {NgModule} from '@angular/core';
import {RouterModule, Routes} from '@angular/router';
import {HomeComponent} from "./pages/home/home.component";
import {ErrorComponent} from "./pages/error/error.component";
import {LoginComponent} from "./pages/login/login.component";
import {RegistrationComponent} from "./pages/registration/registration.component";
import {ProfileComponent} from "./pages/profile/profile.component";
import {ChatComponent} from "./pages/chat/chat.component";
import {ListingComponent} from "./pages/listing/listing.component";
import {ListingsComponent} from "./pages/listings/listings.component";
import {LogoutComponent} from "./pages/logout/logout.component";
import {ListingFormComponent} from "./pages/listing-form/listing-form.component";
import {SignupSuccessComponent} from "./pages/signup-success/signup-success.component";
import {ProfileEditComponent} from "./pages/profile-edit/profile-edit.component";
import {ReviewEditComponent} from "./pages/review-edit/review-edit.component";
import {LoginSuccessComponent} from "./pages/login-success/login-success.component";
import {PrivacyComponent} from "./pages/privacy/privacy.component";
import {TermsComponent} from "./pages/terms/terms.component";

const routes: Routes = [
  {path: "", component: HomeComponent},
  {path: "chat", component: ChatComponent},
  {path: "listings", component: ListingsComponent},
  {path: "listing/new", component: ListingFormComponent},
  {path: "listing/:id", component: ListingComponent},
  {path: "listing/edit/:id", component: ListingFormComponent},
  {path: "login", component: LoginComponent},
  {path: "loginsuccess", component: LoginSuccessComponent},
  {path: "logout", component: LogoutComponent},
  {path: "profile/:id", component: ProfileComponent},
  {path: "profile/edit/:id", component: ProfileEditComponent},
  {path: "privacy", component: PrivacyComponent},
  {path: "register", component: RegistrationComponent},
  {path: "review/edit/:id", component: ReviewEditComponent},
  {path: "signupsuccess", component: SignupSuccessComponent},
  {path: "terms", component: TermsComponent},
  {path: "**", component: ErrorComponent}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {
}

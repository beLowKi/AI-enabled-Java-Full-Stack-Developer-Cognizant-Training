import { Component } from '@angular/core';
import { ProfilePicture } from '../profile-picture/profile-picture';
import { SkillsList } from '../skills-list/skills-list';

@Component({
  imports: [ProfilePicture, SkillsList],
  selector: 'app-main-content',
  styleUrl: './main-content.css',
  templateUrl: './main-content.html',
})
export class MainContent {}

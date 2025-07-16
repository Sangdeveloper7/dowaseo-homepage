package com.withhelp.coomooz.data.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@EntityListeners(AuditingEntityListener.class)
@Table(name = "Introduce")
public class Introduce {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Builder
    public Introduce(Long id, String content) {
        this.id = id;
        this.content = content;
    }

    public void updateContent(String content) {
        this.content = content;
    }
}

/*
[
  {
    "type": "header",
    "data": {
      "title": "About Us",
      "subtitle": "KUMUZ is an education technology company that creates a better future for children by shaping their reading habits."
    }
  },
  {
    "type": "ceoMessage",
    "data": {
      "title": "From the CEO",
      "name": "Sanghyun Kim",
      "position": "CEO",
      "imageUrl": "/images/ceo-photo.jpg",
      "quote": "KUMUZ is more than just a product, it's an innovation that changes the future of children. Reading is the foundation of all learning and the driving force behind creativity and thinking. We are creating an environment where children naturally fall in love with books through the intersection of technology and education. Together, we will build a brighter future for children."
    }
  },
  {
    "type": "history",
    "data": {
      "title": "Our company history",
      "subtitle": "traces the growth and development of Kumuzu.",
      "timeline": [
        {
          "year": "2024",
          "milestone": "Today",
          "details": [
            "Officially launched the reading challenge platform",
            "Obtained Ministry of Education certification",
            "Achieved 100,000 monthly active users"
          ]
        },
        {
          "year": "2023",
          "milestone": "Expanded",
          "details": [
            "Attracted Series A investment (KRW 5 billion)",
            "Moved to expand headquarters",
            "Signed a business agreement with the National Education Agency"
          ]
        },
        {
          "year": "2022",
          "milestone": "Grew",
          "details": [
            "Officially launched the mobile app",
            "Won the grand prize at the K-ICT Startup Competition",
            "Reached 50 employees"
          ]
        },
        {
          "year": "2021",
          "milestone": "Founded",
          "details": [
            "Incorporated KUMUZ",
            "Started developing the reading education platform",
            "Attracted angel investment (KRW 1 billion)"
          ]
        }
      ]
    }
  },
  {
    "type": "organization",
    "data": {
      "title": "Organization chart & team introduction",
      "subtitle": "Our team of experts is full of passion and professionalism.",
      "teams": [
        { "name": "Management", "members": "CEO, CTO, CFO", "description": "Strategy and decision-making" },
        { "name": "Development Team", "members": "Frontend, Backend, AI", "description": "Platform development and technology innovation" },
        { "name": "Education Team", "members": "Experts in education and child psychology", "description": "Content planning and curriculum design" },
        { "name": "Design Team", "members": "UI/UX, graphic design", "description": "User experience and visual design" },
        { "name": "Marketing", "members": "Branding, Performance Marketing", "description": "Brand building and customer acquisition" },
        { "name": "Customer Support", "members": "Customer consultation, technical support", "description": "Customer satisfaction and service quality management" }
      ],
      "metrics": [
        { "value": "87", "label": "Total Employees" },
        { "value": "5.2 years", "label": "Average Experience" }
      ]
    }
  },
  {
    "type": "location",
    "data": {
      "title": "Directions",
      "subtitle": "Feel free to visit us at our headquarters.",
      "mapImageUrl": "/images/map.png",
      "address": {
        "label": "Address",
        "value": "15F, Kumuzu Building, 123, Teheran-ro, Gangnam-gu, Seoul, Korea"
      },
      "phone": {
        "label": "Main phone number",
        "value": "02-1234-5678"
      },
      "email": {
        "label": "Email",
        "value": "contact@coomooz.com"
      },
      "transport": [
        {
          "type": "Subway",
          "lines": [
            "Line 2 Yeoksam Station Exit 3, 5 min. walk",
            "Bundang Line Seolleung Station Exit 1, 7-minute walk"
          ]
        },
        {
          "type": "Bus",
          "lines": [
            "No. 146, 740, 341, 360",
            "Get off at Yeoksam Station stop"
          ]
        },
        {
          "type": "Car",
          "lines": [
            "Underground parking lot available",
            "Free parking for 1 hour"
          ]
        }
      ]
    }
  }
]
*/

package org.junit;

import java.io.IOException;

import org.base.SeleniumBase;

import pom.page.AdactinHotal_Pom;

	public class AdactinHotal extends SeleniumBase{

		public static void main(String[] args) throws InterruptedException, IOException {
				
				browserStart("chrome");
				urlTimes("https://adactinhotelapp.com/", 10);
				
				AdactinHotal_Pom ad=new AdactinHotal_Pom();
				
												/* register */
				
//				Thread.sleep(2000);
//				ad.getReg().click();
//				
//				Thread.sleep(2000);
//				keyData(ad.getUser(), "karthikmsk");
//				keyData(ad.getPass(), "asdf;lkj");
//				keyData(ad.getConf_pass(), "asdf;lkj");
//				keyData(ad.getFullname(), "Karthik M S");
//				keyData(ad.getMail(), "karthik879597@gmail.com");
//				Thread.sleep(30000);
//				ad.getBox().click();
//				Thread.sleep(2000);
//				ad.getSubmit().click();
//				
//				times(15);
//				
//				ad.getGolog().click();
//				
//				times(15);

				keyData(ad.getUser(), "karthikmsk");
				keyData(ad.getPass(), "M8N12U");
				Thread.sleep(500);
				ad.getLogin().click();
				
												/*booking page*/
				
				selectByInd(ad.getLoco(), "ind" , 3);
				selectByInd(ad.getHotal(), "ind" , 3);
				selectByInd(ad.getRoom(), "ind" , 3);
				selectByInd(ad.getRoomno(), "ind" , 3);

				jsSet(ad.getDatein(), "25/09/2015");				//using js sendkeys for already filled input section
				jsSet(ad.getDateout(), "27/09/2015");
				
				selectByInd(ad.getAdult(), "ind" , 2);
				selectByInd(ad.getChld(), "ind" , 1);
				
				ad.getSubmit().click();
				
												/*	confirm	  */
				
				ad.getRadio().click();
				ad.getContineu().click();
				
												/*	book now  */
				
				keyData(ad.getFname(), "karthik"); 
				keyData(ad.getLname(), "shankar");
				keyData(ad.getAdd(), "1/2, Ammapet main road, Salem, TamilNadu, India - 636001");
				keyData(ad.getCcnum(), "6543 8765 4589 2345");
				selectByInd(ad.getCctype(), "ind", 1);
				selectByInd(ad.getExpm(), "ind", 4);
				selectByInd(ad.getExpy(), "ind", 5);
				keyData(ad.getCvv(), "765");
				ad.getBooknow().click();
				
				System.out.println(ad.getOrder().getAttribute("value"));
				System.out.println(ad.getFname().getAttribute("value"));
				System.out.println(ad.getLname().getAttribute("value"));
				
			}

		}
	

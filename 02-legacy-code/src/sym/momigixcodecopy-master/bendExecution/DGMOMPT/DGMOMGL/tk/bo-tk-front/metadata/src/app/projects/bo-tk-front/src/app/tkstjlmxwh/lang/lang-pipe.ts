
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/tkstjlmxwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"tkMainId_3b381309_c7e9":"题库主表Id","GridField/tkMainId_3b381309_c7e9/editor/tkMainId_3b381309_eu8n":"题库主表Id","GridField/tkMainId_3b381309_c7e9/editor/TextBox/tkMainId_3b381309_eu8n/placeHolder":"","tkChildId_44306d51_b1ns":"题库子表Id","GridField/tkChildId_44306d51_b1ns/editor/tkChildId_44306d51_s7cq":"题库子表Id","GridField/tkChildId_44306d51_b1ns/editor/TextBox/tkChildId_44306d51_s7cq/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"题库刷题记录维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsymstjlmxb-tab-page":"刷题记录明细表","dgmomglsymstjlmxb-component-ref":"","dgmomglsymstjlmxb-tab-toolbar":"","dgmomglsymstjlmxbAddButton":"新增","dgmomglsymstjlmxbRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","taskNumber_c901f2db_l7gc":"任务编号","TextBox/taskNumber_c901f2db_l7gc/placeHolder":"","taskStatus_ab95b8d2_wybw":"任务状态","EnumField/taskStatus_ab95b8d2_wybw/placeHolder":"","EnumField/taskStatus_ab95b8d2_wybw/enumData/0":"进行中","EnumField/taskStatus_ab95b8d2_wybw/enumData/1":"已完成","stUser_51268be6_zwhs":"刷题人","TextBox/stUser_51268be6_zwhs/placeHolder":"","startTime_b7585700_n9ae":"开始时间","DateBox/startTime_b7585700_n9ae/placeHolder":"","endTime_5f2ef118_zwbl":"结束时间","DateBox/endTime_5f2ef118_zwbl/placeHolder":"","dgmomglsymstjlmxb-component":"","dgmomglsymstjlmxb-component-layout":"","dataGrid_dgmomglsymstjlmxb":"","DataGrid/dataGrid_dgmomglsymstjlmxb/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsymstjlmxb/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsymstjlmxb/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsymstjlmxb/OperateColumn":"操作","tkChildId_9bfda0fb_ybat":"题库子表Id","GridField/tkChildId_9bfda0fb_ybat/editor/tkChildId_9bfda0fb_jrt9":"题库子表Id","GridField/tkChildId_9bfda0fb_ybat/editor/TextBox/tkChildId_9bfda0fb_jrt9/placeHolder":"","tkMainId_54cea667_xzm8":"题库主表Id","GridField/tkMainId_54cea667_xzm8/editor/tkMainId_54cea667_ufmw":"题库主表Id","GridField/tkMainId_54cea667_xzm8/editor/TextBox/tkMainId_54cea667_ufmw/placeHolder":"","bcChooseAnswer_0bcc7345_ocl5":"本次答案","GridField/bcChooseAnswer_0bcc7345_ocl5/editor/bcChooseAnswer_0bcc7345_jkld":"本次答案","GridField/bcChooseAnswer_0bcc7345_ocl5/editor/TextBox/bcChooseAnswer_0bcc7345_jkld/placeHolder":"","stNumber_bec6fda7_yezi":"刷题次数","GridField/stNumber_bec6fda7_yezi/editor/stNumber_bec6fda7_xyju":"刷题次数","GridField/stNumber_bec6fda7_yezi/editor/NumberSpinner/stNumber_bec6fda7_xyju/placeHolder":"","isCorrect_5963aed0_wkzc":"是否正确","GridField/isCorrect_5963aed0_wkzc/enumData/0":" ","GridField/isCorrect_5963aed0_wkzc/enumData/1":"正确","GridField/isCorrect_5963aed0_wkzc/enumData/2":"错误"}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-tk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "tkstjlmxwh/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}

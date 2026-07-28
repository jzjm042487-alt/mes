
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-tk-front/tkwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/topicType_8f080c09_v2df/placeHolder":"","TextBox/topic_85a678eb_3dis/placeHolder":"","TextBox/knowledgePoints_514ba33d_f9l3/placeHolder":"","GridField/analysis_f584f57a_ngxx/editor/MultiTextBox/analysis_f584f57a_judu/placeHolder":"","GridField/correctAnswer_75dbdc19_kt32/editor/correctAnswer_75dbdc19_wj2x":"正确答案","GridField/correctAnswer_75dbdc19_kt32/editor/TextBox/correctAnswer_75dbdc19_wj2x/placeHolder":"","GridField/correctAnswer_75dbdc19_kt32/enumData/否":"否","GridField/correctAnswer_75dbdc19_kt32/enumData/是":"是","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"题库维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomglsymtkmxb-tab-page":"题库明细表","dgmomglsymtkmxb-component-ref":"","dgmomglsymtkmxb-tab-toolbar":"","dgmomglsymtkmxbAddButton":"新增","dgmomglsymtkmxbRemoveButton":"删除","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","topic_85a678eb_3dis":"题目","MultiTextBox/topic_85a678eb_3dis/placeHolder":"","topicType_8f080c09_v2df":"题目类型","EnumField/topicType_8f080c09_v2df/placeHolder":"","EnumField/topicType_8f080c09_v2df/enumData/0":"单选","EnumField/topicType_8f080c09_v2df/enumData/1":"多选","EnumField/topicType_8f080c09_v2df/enumData/2":"判断","EnumField/topicType_8f080c09_v2df/enumData/3":"计算题","EnumField/topicType_8f080c09_v2df/enumData/4":"解答题","grade_2256338f_xhhm":"等级","TextBox/grade_2256338f_xhhm/placeHolder":"","knowledgePoints_514ba33d_f9l3":"知识点","MultiTextBox/knowledgePoints_514ba33d_f9l3/placeHolder":"","dgmomglsymtkmxb-component":"","dgmomglsymtkmxb-component-layout":"","dataGrid_dgmomglsymtkmxb":"","DataGrid/dataGrid_dgmomglsymtkmxb/lineNumberTitle":"","DataGrid/dataGrid_dgmomglsymtkmxb/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomglsymtkmxb/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomglsymtkmxb/OperateColumn":"操作","momOption_c3771d3c_3ysi":"选项","GridField/momOption_c3771d3c_3ysi/editor/momOption_c3771d3c_kp20":"选项","GridField/momOption_c3771d3c_3ysi/editor/TextBox/momOption_c3771d3c_kp20/placeHolder":"","correctAnswer_75dbdc19_kt32":"正确答案","GridField/correctAnswer_75dbdc19_kt32/enumData/0":"否","GridField/correctAnswer_75dbdc19_kt32/enumData/1":"是","analysis_f584f57a_ngxx":"解析","GridField/analysis_f584f57a_ngxx/editor/analysis_f584f57a_judu":"解析","GridField/analysis_f584f57a_ngxx/editor/TextBox/analysis_f584f57a_judu/placeHolder":""}};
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
          const versionKey = "tkwh/" + langCode + ".json";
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

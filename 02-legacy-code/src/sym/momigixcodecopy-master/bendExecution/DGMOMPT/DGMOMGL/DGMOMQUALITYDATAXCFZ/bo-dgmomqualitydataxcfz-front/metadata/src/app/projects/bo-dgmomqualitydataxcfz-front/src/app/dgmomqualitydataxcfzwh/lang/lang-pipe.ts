
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/dgmomqualitydataxcfzwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-edit":"编辑","button-delete":"删除","momGroupingType_b1a2030a_p10t":"分组类型","GridField/momGroupingType_b1a2030a_p10t/enumData/0":"检查项目分组","GridField/momGroupingType_b1a2030a_p10t/enumData/1":"探伤项目分组","GridField/momGroupingType_b1a2030a_p10t/enumData/2":"生产项目分组","GridField/momGroupingType_b1a2030a_p10t/enumData/3":"缺陷项目分组","GridField/momGroupingType_b1a2030a_p10t/enumData/4":"评片项目分组","toolBarItem-hr50":"删除","EnumField/momGroupingType_b1a2030a_hlu1/enumData/0":"检查项目分组","momGroupingType_b1a2030a_hlu1":"分组类型","EnumField/momGroupingType_b1a2030a_hlu1/placeHolder":"","EnumField/momGroupingType_b1a2030a_hlu1/enumData/1":"检查项目分组","EnumField/momGroupingType_b1a2030a_hlu1/enumData/2":"探伤项目分组","EnumField/momGroupingType_b1a2030a_hlu1/enumData/3":"生产项目分组","EnumField/momGroupingType_b1a2030a_hlu1/enumData/4":"缺陷项目分组","EnumField/momGroupingType_b1a2030a_hlu1/enumData/5":"评片项目分组","toolBarItem-zv5z":"删除","toolBarItem-4r58":"新增","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"项次分组维护","page-header-toolbar":"","button-save":"保存","toolBarItem-u61x":"新增行","button-cancel":"取消","page-main":"","contentcontainer_4436":"","dgmomqualitydataxcfz-u17p-component-ref":"","header_2474":"","Header/header_2474/mainTitle":"项次分组","Header/header_2474/subTitle":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momItemGrouping_b104fe1f_hqlu":"项次分组","GridField/momItemGrouping_b104fe1f_hqlu/editor/momItemGrouping_b104fe1f_6265":"项次分组","GridField/momItemGrouping_b104fe1f_hqlu/editor/TextBox/momItemGrouping_b104fe1f_6265/placeHolder":"","momNotes_89ce2a8a_l88p":"备注","GridField/momNotes_89ce2a8a_l88p/editor/momNotes_89ce2a8a_omk7":"备注","GridField/momNotes_89ce2a8a_l88p/editor/MultiTextBox/momNotes_89ce2a8a_omk7/placeHolder":"","dgmomqualitydataxcfz-u17p-component":"","dgmomqualitydataxcfz-u17p-form-section":"","Section/dgmomqualitydataxcfz-u17p-form-section/mainTitle":"项次分组","Section/dgmomqualitydataxcfz-u17p-form-section/subTitle":"","dgmomqualitydataxcfz-u17p-form-layout":"","GroupingType_f038e4c1_pc1w":"分组类型","EnumField/GroupingType_f038e4c1_pc1w/placeHolder":"","EnumField/GroupingType_f038e4c1_pc1w/enumData/1":"检查项目分组","EnumField/GroupingType_f038e4c1_pc1w/enumData/2":"探伤项目分组","EnumField/GroupingType_f038e4c1_pc1w/enumData/3":"生产项目分组","EnumField/GroupingType_f038e4c1_pc1w/enumData/4":"缺陷项目分组","EnumField/GroupingType_f038e4c1_pc1w/enumData/5":"评片项目分组"}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomqualitydataxcfz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomqualitydataxcfzwh/" + langCode + ".json";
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

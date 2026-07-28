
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/instructorupfiles/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"datafilesAddButton":"新增","button-data-import":"导入","button-data-export":"导出","TextBox/flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"指导书上传","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","datafiles-tab-page":"附件上传","datafiles-component-ref":"","datafiles-tab-toolbar":"","datafilesRemoveButton":"删除","tabToolbarItem-y9ac":"上传","tabToolbarItem-mh8x":"下载","tabToolbarItem-pm87":"批量下载","tabToolbarItem-cv3q":"预览","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","instructorCode_bb143066_2ly8":"指导书编号","TextBox/instructorCode_bb143066_2ly8/placeHolder":"","instructorName_b3f545f0_g59s":"指导书名称","TextBox/instructorName_b3f545f0_g59s/placeHolder":"","flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz":"探伤方式","LookupEdit/flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz/placeHolder":"","LookupEdit/flawDetection_FlawDetection_MomTsMethod_b68034ab_u7bz/dialogTitle":"","instructorType_9536972d_3vrf":"指导书类型","EnumField/instructorType_9536972d_3vrf/placeHolder":"","EnumField/instructorType_9536972d_3vrf/enumData/0":"指导书","EnumField/instructorType_9536972d_3vrf/enumData/1":"示意图","createInfo_CreatedBy_a98a0e49_fucz":"创建人","TextBox/createInfo_CreatedBy_a98a0e49_fucz/placeHolder":"","createInfo_CreatedOn_a98a0e49_fz99":"创建时间","DateBox/createInfo_CreatedOn_a98a0e49_fz99/placeHolder":"","createInfo_LastChangedBy_a98a0e49_kk9n":"最后修改人","TextBox/createInfo_LastChangedBy_a98a0e49_kk9n/placeHolder":"","createInfo_LastChangedOn_a98a0e49_d30i":"最后修改时间","DateBox/createInfo_LastChangedOn_a98a0e49_d30i/placeHolder":"","datafiles-component":"","datafiles-component-layout":"","dataGrid_datafiles":"","DataGrid/dataGrid_datafiles/lineNumberTitle":"","DataGrid/dataGrid_datafiles/OperateEditButton":"编辑","DataGrid/dataGrid_datafiles/OperateDeleteButton":"删除","DataGrid/dataGrid_datafiles/OperateColumn":"操作","filesUP_AttachmentId_745d7292_v3h6":"附件Id","GridField/filesUP_AttachmentId_745d7292_v3h6/editor/filesUP_AttachmentId_745d7292_q8dm":"附件Id","GridField/filesUP_AttachmentId_745d7292_v3h6/editor/TextBox/filesUP_AttachmentId_745d7292_q8dm/placeHolder":"","filesUP_FileName_745d7292_lz45":"附件名称","GridField/filesUP_FileName_745d7292_lz45/editor/filesUP_FileName_745d7292_rseb":"附件名称","GridField/filesUP_FileName_745d7292_lz45/editor/TextBox/filesUP_FileName_745d7292_rseb/placeHolder":"","filesUP_FileSize_745d7292_azj3":"附件大小","GridField/filesUP_FileSize_745d7292_azj3/editor/filesUP_FileSize_745d7292_c369":"附件大小","GridField/filesUP_FileSize_745d7292_azj3/editor/NumberSpinner/filesUP_FileSize_745d7292_c369/placeHolder":"","filesUP_FileCreateTime_745d7292_7r8c":"附件上传时间","GridField/filesUP_FileCreateTime_745d7292_7r8c/editor/filesUP_FileCreateTime_745d7292_q6aw":"附件上传时间","GridField/filesUP_FileCreateTime_745d7292_7r8c/editor/DateBox/filesUP_FileCreateTime_745d7292_q6aw/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "instructorupfiles/" + langCode + ".json";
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

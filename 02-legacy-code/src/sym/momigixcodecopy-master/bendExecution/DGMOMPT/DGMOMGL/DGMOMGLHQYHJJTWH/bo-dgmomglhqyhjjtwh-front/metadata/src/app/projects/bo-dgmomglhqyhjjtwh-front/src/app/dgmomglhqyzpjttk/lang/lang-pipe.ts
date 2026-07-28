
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/dgmomglhqyzpjttk/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/73e5d149-2c20-43e3-b6ff-1073bd93b0e1":"主键","QueryScheme/query-scheme-1/73e5d149-2c20-43e3-b6ff-1073bd93b0e1/placeHolder":"","QueryScheme/query-scheme-1/698a6d0e-5c34-4f3e-b10c-c658140686a6":"版本","QueryScheme/query-scheme-1/698a6d0e-5c34-4f3e-b10c-c658140686a6/placeHolder":"","QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a":"简图名称","QueryScheme/query-scheme-1/f4dc733f-7dda-426d-8b14-0a1099c70a5a/placeHolder":"","QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155":"简图编号","QueryScheme/query-scheme-1/1a1fe30e-7413-4d22-a1d7-8e4b78370155/placeHolder":"","QueryScheme/query-scheme-1/35ced85a-4fd6-49ff-a18a-f466a068f905":"附件Id","QueryScheme/query-scheme-1/35ced85a-4fd6-49ff-a18a-f466a068f905/placeHolder":"","QueryScheme/query-scheme-1/35ced85a-1497-4526-86f9-290aab400e0b":"附件名称","QueryScheme/query-scheme-1/35ced85a-1497-4526-86f9-290aab400e0b/placeHolder":"","QueryScheme/query-scheme-1/35ced85a-dd56-4cab-a54b-577a65f9eb6e":"附件大小","QueryScheme/query-scheme-1/35ced85a-dd56-4cab-a54b-577a65f9eb6e/placeHolder":"","QueryScheme/query-scheme-1/35ced85a-a1f5-4f6c-9c82-ddb10864c652":"附件上传时间","QueryScheme/query-scheme-1/35ced85a-a1f5-4f6c-9c82-ddb10864c652/placeHolder":"","QueryScheme/query-scheme-1/0860ee7b-b8a4-4168-a569-10ad23900906":"简图图片","QueryScheme/query-scheme-1/0860ee7b-b8a4-4168-a569-10ad23900906/placeHolder":"","QueryScheme/query-scheme-1/fdac0b52-be87-4e4b-beb8-65af1d002b7b":"数据新增和更新的人和时间","QueryScheme/query-scheme-1/fdac0b52-be87-4e4b-beb8-65af1d002b7b/placeHolder":"","QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/placeHolder":"","QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/control/enumValues/true":"true","QueryScheme/query-scheme-1/c1e2df26-8662-49e5-817d-65016653f54c/control/enumValues/false":"false","QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/placeHolder":"","QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/control/enumValues/true":"true","QueryScheme/query-scheme-1/eccfb600-c61c-4490-9813-a095d72ec2a2/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"装配简图图库","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_0638":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","diagramName_f4dc733f_5zew":"简图名称","diagramCode_1a1fe30e_lfoo":"简图编号","diagramFileimg_0860ee7b_p14a":"简图图片","modalcontainer_0638_dgmomglhqyzpjtwh_header-extend-container":"","modalcontainer_0638_dgmomglhqyzpjtwh_header-extend-template":"","modalcontainer_0638_dgmomglhqyzpjtwh_main-extend":"","modalcontainer_0638_dgmomglhqyzpjtwh_main-extend-template":"","modalcontainer_0638_dgmomglhqyzpjtwh_root-component":"","modalcontainer_0638_dgmomglhqyzpjtwh_root-layout":"","modalcontainer_0638_dgmomglhqyzpjtwh_page-layout":"","modalcontainer_0638_dgmomglhqyzpjtwh_page-container":"","modalcontainer_0638_dgmomglhqyzpjtwh_page-header":"","modalcontainer_0638_dgmomglhqyzpjtwh_header-nav":"","modalcontainer_0638_dgmomglhqyzpjtwh_header-title-container":"","modalcontainer_0638_dgmomglhqyzpjtwh_page-header-title":"","modalcontainer_0638_dgmomglhqyzpjtwh_title":"装配简图维护","modalcontainer_0638_dgmomglhqyzpjtwh_page-header-toolbar":"","modalcontainer_0638_dgmomglhqyzpjtwh_button-add":"新增","modalcontainer_0638_dgmomglhqyzpjtwh_button-edit":"编辑","modalcontainer_0638_dgmomglhqyzpjtwh_basic-form-component-ref":"","modalcontainer_0638_dgmomglhqyzpjtwh_footer-buttons":"","modalcontainer_0638_dgmomglhqyzpjtwh_button-save":"保存","modalcontainer_0638_dgmomglhqyzpjtwh_button-cancel":"取消","modalcontainer_0638_dgmomglhqyzpjtwh_basic-form-component":"","modalcontainer_0638_dgmomglhqyzpjtwh_basic-form-section":"","modalcontainer_0638_dgmomglhqyzpjtwh_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_0638_dgmomglhqyzpjtwh_Section/basic-form-section/subTitle":"","modalcontainer_0638_dgmomglhqyzpjtwh_basic-form-layout":"","modalcontainer_0638_dgmomglhqyzpjtwh_diagramName_34a38957_2wmj":"简图名称","modalcontainer_0638_dgmomglhqyzpjtwh_TextBox/diagramName_34a38957_2wmj/placeHolder":"","modalcontainer_0638_dgmomglhqyzpjtwh_diagramCode_34040576_nsbs":"简图编号","modalcontainer_0638_dgmomglhqyzpjtwh_TextBox/diagramCode_34040576_nsbs/placeHolder":"","modalcontainer_0638_dgmomglhqyzpjtwh_header-image":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyzpjttk/" + langCode + ".json";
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

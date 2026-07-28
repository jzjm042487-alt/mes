
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTRepository } from '../../models/dgmomhqyzpjtrepository';
import { Modalcontainer0638dgmomglhqyzpjtwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer0638dgmomglhqyzpjtwhbasicformviewmodeluploadHeadImage1Handler } from '../../viewmodels/handlers/basicformviewmodeluploadheadimage1handler';
import { DGMOMGLHQYZPJTWHFrmControllerService as DGMOMGLHQYZPJTWHFrmControllerService1 } from '../../services/dgmomglhqyzpjtwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYZPJTWH-x5d7-component_dgmomglhqyzpjtwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0638dgmomglhqyzpjtwhDGMOMHQYZPJTRepository },
        Modalcontainer0638dgmomglhqyzpjtwhLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYZPJTWH-x5d7-component_dgmomglhqyzpjtwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodelUIState },
        DGMOMGLHQYZPJTWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer0638dgmomglhqyzpjtwhbasicformviewmodeluploadHeadImage1Handler, multi: true },
]
})
export class Modalcontainer0638dgmomglhqyzpjtwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer0638dgmomglhqyzpjtwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0638dgmomglhqyzpjtwhLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_0638_dgmomglhqyzpjtwh_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_0638_dgmomglhqyzpjtwh_Section/basic-form-section/subTitle", this.lang, "");
    diagramName_34a38957_2wmj_PlaceHolder = this.langService.transform("modalcontainer_0638_dgmomglhqyzpjtwh_TextBox/diagramName_34a38957_2wmj/placeHolder", this.lang, "");
    diagramCode_34040576_nsbs_PlaceHolder = this.langService.transform("modalcontainer_0638_dgmomglhqyzpjtwh_TextBox/diagramCode_34040576_nsbs/placeHolder", this.lang, "");
}
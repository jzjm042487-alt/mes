
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer8557hqydictionarycardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository } from '../../models/dgmomglhqyzdglrepository';
import { Modalcontainer8557hqydictionarycardLangService } from '../../lang/lang-pipe';

import { Modalcontainer8557hqydictionarycardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8557hqydictionarycardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { FORM_RULE_PUSH_MODE } from '@farris/devkit';


@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HQYDictionaryCard-7hlb-component_hqydictionarycard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8557hqydictionarycardDGMOMGLHQYZDGLRepository },
        Modalcontainer8557hqydictionarycardLangService,
        { provide: NAMESPACE, useValue: 'HQYDictionaryCard-7hlb-component_hqydictionarycard' },        
    
        { provide: FORM_RULE_PUSH_MODE, useValue: 'pushToVO' },
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8557hqydictionarycardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8557hqydictionarycardBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8557hqydictionarycardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer8557hqydictionarycardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8557hqydictionarycardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8557hqydictionarycardLangService,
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
        super.ngAfterViewInit();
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
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8557_hqydictionarycard_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8557_hqydictionarycard_Section/basic-form-section/subTitle", this.lang, "");
    dictionaryStatus_2a3e6372_10cwEnumData = [
        {
            "name": this.langService.transform("modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/enumData/0", this.lang, "启用"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/enumData/1", this.lang, "停用"),
            "value": "1",
            "disabled": false
        }
    ];
    dictionaryStatus_2a3e6372_10cw_PlaceHolder = this.langService.transform("modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/placeHolder", this.lang, "");
    dictionaryNumber_67e7a6b5_hysr_PlaceHolder = this.langService.transform("modalcontainer_8557_hqydictionarycard_TextBox/dictionaryNumber_67e7a6b5_hysr/placeHolder", this.lang, "");
    dictionaryName_220c5fe1_ha5j_PlaceHolder = this.langService.transform("modalcontainer_8557_hqydictionarycard_TextBox/dictionaryName_220c5fe1_ha5j/placeHolder", this.lang, "");
    dictionaryType_e112e81c_y485_PlaceHolder = this.langService.transform("modalcontainer_8557_hqydictionarycard_TextBox/dictionaryType_e112e81c_y485/placeHolder", this.lang, "");
    dictionaryRemark_377d3b17_g36m_PlaceHolder = this.langService.transform("modalcontainer_8557_hqydictionarycard_TextBox/dictionaryRemark_377d3b17_g36m/placeHolder", this.lang, "");
}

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

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository } from '../../models/dgmomglhqyhbjhmbrepository';
import { Modalcontainer5178dgmomglhqyhbjhmbLangService } from '../../lang/lang-pipe';

import { Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLHQYHBJHMB-zrma-component_dgmomglhqyhbjhmb_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer5178dgmomglhqyhbjhmbDGMOMGLHQYHBJHMBRepository },
        Modalcontainer5178dgmomglhqyhbjhmbLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLHQYHBJHMB-zrma-component_dgmomglhqyhbjhmb' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer5178dgmomglhqyhbjhmbBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh')
    momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer5178dgmomglhqyhbjhmbBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer5178dgmomglhqyhbjhmbLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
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
        this.componentManagerService.appendControl('momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh', this.momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh);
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWareHouseIdMomWareHouseIdMomWarehouseName2de94ca2fquhDialogTitle = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/dialogTitle", this.lang, "");
    momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh_PlaceHolder = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquh/placeHolder", this.lang, "");
    momWareHouseId_MomWareHouseId_MomWarehouseName_2de94ca2_fquhQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momTemplateName_ec3cd45c_cmuj_PlaceHolder = this.langService.transform("modalcontainer_4546_dgmomglhqyhbjhmblist_modalcontainer_5178_dgmomglhqyhbjhmb_TextBox/momTemplateName_ec3cd45c_cmuj/placeHolder", this.lang, "");
}